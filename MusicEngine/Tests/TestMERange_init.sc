/*********************************************************************************************
* MusicEngine - A dynamic music library for SuperCollider   								 *
* Copyright (C) 2026 Siiril									    							 *
* Licensed under GPLv3. See LICENSE file for details.			    						 *
*********************************************************************************************/

TestMERange_init : UnitTest {

	/* Unit Tests for .new(<Chord Symbol>) performed as E2E tests */

	/****************************************************************************************/

	test_new_validInputSize0 {
		var newR = MERange.new(0);

		10.do { newR.add(nil) };

		this.assert(
			newR.size == 1,
			"Testing .new method size 0: Sould return maximum size of 1."
		)
	}

	/****************************************************************************************/

	test_new_validInputSize1 {
		var newR = MERange.new(1);

		10.do { newR.add(nil) };

		this.assert(
			newR.size == 4,
			"Testing .new method size 1: Sould return maximum size of 4."
		)
	}

	/****************************************************************************************/

	test_new_validInputSize127 {
		var newR = MERange.new(127);

		127.do { newR.add(nil) };

		this.assert(
			newR.size == 127,
			"Testing .new method size 127: Sould return MERange of size 127."
		)
	}

	/****************************************************************************************/

	test_new_invalidInputSize {

		this.assertException(
			{ MERange.new(-1) },
			Error,
			"Testing MERange size -1. Should throw Error."
		)
	}

	/****************************************************************************************/

	test_new_invalidInputDataTypes {
		var fixtures = [0.0, '0.0', "0.0", $0, [0.0]];

		fixtures.do { |f|
			this.assertException(
				{ MERange.new(f) },
				Error,
				"Testing MERange with input type: %s. Should throw Error.".format(f.class)
			);
		};
	}
}