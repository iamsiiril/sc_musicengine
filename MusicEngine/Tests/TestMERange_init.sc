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

	/****************************************************************************************/

	test_with_validInputNoSymbol {
		var fixture = MERange.with(
			nil,
			MENote.newFromName("C-1"),
			MENote.newFromName("E-1"),
			MENote.newFromName("G-1"),
			MENote.newFromName("Bb-1")
		);
		var expect = MERange.new("C7")[..3];

		this.assert(
			(fixture == expect) && fixture.meSymbol.isNil,
			"Testing .with class method, without symbol. Should return true."
		)
	}

	/****************************************************************************************/

	test_with_validInputWithSymbol {
		var fixture = MERange.with(
			MESymbol.new("C7"),
			MENote.newFromName("C-1"),
			MENote.newFromName("E-1"),
			MENote.newFromName("G-1"),
			MENote.newFromName("Bb-1")
		);
		var expect = MERange.new("C7")[..3];

		this.assert(
			(fixture == expect) && fixture.meSymbol.isKindOf(MESymbol),
			"Testing .with class method, with symbol. Should return true."
		)
	}

	/****************************************************************************************/

	test_with_invalidInputNoSymbol {
		var fixture = ["C4", "E4", "G4", "Gb4"];

		this.assertException(
			{ MERange.with(nil, *fixture) },
			Error,
			"Testing .with method with arguments other than MENote. Should throw Error."
		)
	}

	/****************************************************************************************/

	test_with_invalidInputWithValidSymbol {
		var fixture = ["C4", "E4", "G4", "Gb4"];
		var symbol = MESymbol.new("C7");

		this.assertException(
			{ MERange.with(symbol, *fixture) },
			Error,
			"Testing .with method with valid symbol and arguments other than MENote. Should throw Error."
		)
	}

	/****************************************************************************************/

	test_with_invalidSymbolWithValidArguments {
		var f = (
			meNotes: [
				MENote.newFromName("C-1"),
				MENote.newFromName("E-1"),
				MENote.newFromName("G-1"),
				MENote.newFromName("Bb-1")
			],
			symbol: "C7";
		);

		this.assertException(
			{ MERange.with(f.symbol, f.meNotes) },
			Error,
			"Testing .with method with valid meNotes and invalid symbol. Should throw Error."
		)
	}

	/****************************************************************************************/

	test_hash_equalRangesSameOrder {
		var r1 = MERange.new("C7");
		var r2 = MERange.new("C7");

		this.assert(
			r1.hash == r2.hash,
			"Test .hash with similar ranges and same order. Should produce the same hash value."
		)
	}

	/****************************************************************************************/

	test_hash_equalRangesDifferentOrder {
		var r1 = MERange.new("C7");
		var r2 = MERange.new("C7").reverse;

		this.assert(
			r1.hash != r2.hash,
			"Test .hash with similar ranges and different order. Should produce different hash values."
		)
	}

	/****************************************************************************************/

	test_hash_differentRanges {
		var r1 = MERange.new("C7");
		var r2 = MERange.new("C");

		this.assert(
			r1.hash != r2.hash,
			"Test .hash with different ranges. Should produce different hash values."
		)
	}

	/****************************************************************************************/

	test_at_validIndex {
		var f = (
			meRange: MERange.new("C"),
			expect: MENote.newFromName("C-1")
		);

		this.assertEquals(
			f.meRange.at(0),
			f.expect, // Equality in MENotes does not account for degree data.
			"Testing .at method with valid index. MENotes should be equal."
		)
	}

	/****************************************************************************************/

	test_at_invalidIndex {
		var f = (
			meRange: MERange.new("C"),
			indices: [-1, 128]
		);

		f.indices.do { |i|

			this.assertEquals(
				f.meRange.at(i),
				nil,
				"Testing .at method with out-of-range index value: %. Should return nil."
				.format(i);
			)
		};
	}

	/****************************************************************************************/

	test_species {
		var meRange = MERange.new("C");

		this.assertEquals(
			meRange.species,
			MERange,
			"Testing .species instance method. Should return MERange."
		)
	}

	/****************************************************************************************/

	test_size {
		var meRange = MERange.new("C")[..2];
		var expected = 3;

		this.assertEquals(
			meRange.size,
			expected,
			"Testing .size instance method. Should return size 3."
		)
	}

	/****************************************************************************************/

	test_put_validInput {
		var meNote  = MENote.newFromName("C4");
		var meRange = MERange.newClear(4).put(1, meNote);

		this.assertEquals(
			meRange[1],
			meNote,
			"Testing .put instance method. Should have MENote at index 1."
		)
	}

}