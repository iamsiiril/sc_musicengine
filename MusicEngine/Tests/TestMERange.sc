/*********************************************************************************************
* MusicEngine - A dynamic music library for SuperCollider   								 *
* Copyright (C) 2025 Siriil									    							 *
* Licensed under GPLv3. See LICENSE file for details.			    						 *
*********************************************************************************************/

TestMERange : UnitTest {

	/****************************************************************************************/

	test_getOffsets_validInputReverseChromaticUnderOct {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				[0, 1, 1, 2, 2, 3, 4, 4, 5, 5, 6, 6],
				['P1', 'm2', 'M2', 'm3', 'M3', 'P4', 'd5', 'P5', 'm6', 'M6', 'm7', 'M7']
			],
			intervalsArr: [
				MEInterval('M7'),
				MEInterval('m7'),
				MEInterval('M6'),
				MEInterval('m6'),
				MEInterval('P5'),
				MEInterval('d5'),
				MEInterval('P4'),
				MEInterval('M3'),
				MEInterval('m3'),
				MEInterval('M2'),
				MEInterval('m2'),
				MEInterval('P1')
			]
		);

		this.assertEquals(
			MERange.getOffsets(f.intervalsArr),
			f.expected,
			"Testing valid data array: %. Should return %.".format(f.intervalsArr, f.expected)
		);
	}

	/****************************************************************************************/

	test_getOffsets_validInputReverseChromaticOverOct {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				[0, 1, 1, 2, 2, 3, 4, 4, 5, 5, 6, 6],
				['P1', 'm9', 'M9', 'm10', 'M10', 'P11', 'd12', 'P12', 'm13', 'M13', 'm14', 'M14']
			],
			intervalsArr: [
				MEInterval('M14'),
				MEInterval('m14'),
				MEInterval('M13'),
				MEInterval('m13'),
				MEInterval('P12'),
				MEInterval('d12'),
				MEInterval('P11'),
				MEInterval('M10'),
				MEInterval('m10'),
				MEInterval('M9'),
				MEInterval('m9'),
				MEInterval('P1')
			]
		);

		this.assertEquals(
			MERange.getOffsets(f.intervalsArr),
			f.expected,
			"Testing valid data array: %. Should return %.".format(f.intervalsArr, f.expected)
		);
	}

	/****************************************************************************************/

	test_getOffsets_validInputReverseChromaticMixedOcts {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				[0, 1, 1, 2, 2, 3, 4, 4, 5, 5, 6, 6],
				['P1', 'm2', 'M9', 'm3', 'M10', 'P4', 'd12', 'P5', 'm13', 'M6', 'm14', 'M7']
			],
			intervalsArr: [
				MEInterval('M7'),
				MEInterval('m14'),
				MEInterval('M6'),
				MEInterval('m13'),
				MEInterval('P5'),
				MEInterval('d12'),
				MEInterval('P4'),
				MEInterval('M10'),
				MEInterval('m3'),
				MEInterval('M9'),
				MEInterval('m2'),
				MEInterval('P1')
			]
		);

		this.assertEquals(
			MERange.getOffsets(f.intervalsArr),
			f.expected,
			"Testing valid data array: %. Should return %.".format(f.intervalsArr, f.expected)
		);
	}

	/****************************************************************************************/

	test_wrapFirstOctave_validInputChromaticNoWrapUnderOct {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "B"],
				["P1", "m2", "M2", "m3", "M3", "P4", "d5", "P5", "m6", "M6", "m7", "M7"]
			],
			midiNotesArr:   [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
			noteLettersArr: ["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "B"],
			intervalsArr:   ["P1", "m2", "M2", "m3", "M3", "P4", "d5", "P5", "m6", "M6", "m7", "M7"]
		);

		this.assertEquals(
			MERange.wrapFirstOctave(f.midiNotesArr, f.noteLettersArr, f.intervalsArr),
			f.expected,
			"Testing valid MIDI notes array: %, note letters array: %, intervals array: %. Should return %.".format(f.midiNotesArr, f.noteLettersArr, f.intervalsArr, f.expected)
		)
	}

	/****************************************************************************************/

	test_wrapFirstOctave_validInputChromaticNoWrapOverOct {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "B"],
				['P1', 'm9', 'M9', 'm10', 'M10', 'P11', 'd12', 'P12', 'm13', 'M13', 'm14', 'M14']
			],
			midiNotesArr:   [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
			noteLettersArr: ["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "B"],
			intervalsArr:   ['P1', 'm9', 'M9', 'm10', 'M10', 'P11', 'd12', 'P12', 'm13', 'M13', 'm14', 'M14']
		);

		this.assertEquals(
			MERange.wrapFirstOctave(f.midiNotesArr, f.noteLettersArr, f.intervalsArr),
			f.expected,
			"Testing valid MIDI notes array: %, note letters array: %, intervals array: %. Should return %.".format(f.midiNotesArr, f.noteLettersArr, f.intervalsArr, f.expected)
		)
	}

	/****************************************************************************************/

	test_wrapFirstOctave_validInputChromaticNoWrapMixedOcts {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "B"],
				['P1', 'm2', 'M9', 'm3', 'M10', 'P4', 'd12', 'P5', 'm13', 'M6', 'm14', 'M7']
			],
			midiNotesArr:   [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
			noteLettersArr: ["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "B"],
			intervalsArr:   ['P1', 'm2', 'M9', 'm3', 'M10', 'P4', 'd12', 'P5', 'm13', 'M6', 'm14', 'M7']
		);

		this.assertEquals(
			MERange.wrapFirstOctave(f.midiNotesArr, f.noteLettersArr, f.intervalsArr),
			f.expected,
			"Testing valid MIDI notes array: %, note letters array: %, intervals array: %. Should return %.".format(f.midiNotesArr, f.noteLettersArr, f.intervalsArr, f.expected)
		)
	}

	/****************************************************************************************/

	test_wrapFirstOctave_validInputChromaticWrapUnderOct {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "C"],
				['P5', 'm6', 'M6', 'm7', 'M7', 'P1', 'm2', 'M2', 'm3', 'M3', 'P4', 'd5']
			],
			midiNotesArr:   [5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16],
			noteLettersArr: ["F", "G", "G", "A", "A", "B", "C", "C", "D", "D", "E", "E"],
			intervalsArr:   ['P1', 'm2', 'M2', 'm3', 'M3', 'P4', 'd5', 'P5', 'm6', 'M6', 'm7', 'M7']
		);

		this.assertEquals(
			MERange.wrapFirstOctave(f.midiNotesArr, f.noteLettersArr, f.intervalsArr),
			f.expected,
			"Testing valid MIDI notes array: %, note letters array: %, intervals array: %. Should return %.".format(f.midiNotesArr, f.noteLettersArr, f.intervalsArr, f.expected)
		)
	}

	/****************************************************************************************/

	test_wrapFirstOctave_validInputChromaticWrapOverOct {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "C"],
				['P12', 'm13', 'M13', 'm14', 'M14', 'P1', 'm9', 'M9', 'm10', 'M10', 'P11', 'd12']
			],
			midiNotesArr:   [5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16],
			noteLettersArr: ["F", "G", "G", "A", "A", "B", "C", "C", "D", "D", "E", "E"],
			intervalsArr:   ['P1', 'm9', 'M9', 'm10', 'M10', 'P11', 'd12', 'P12', 'm13', 'M13', 'm14', 'M14']
		);

		this.assertEquals(
			MERange.wrapFirstOctave(f.midiNotesArr, f.noteLettersArr, f.intervalsArr),
			f.expected,
			"Testing valid MIDI notes array: %, note letters array: %, intervals array: %. Should return %.".format(f.midiNotesArr, f.noteLettersArr, f.intervalsArr, f.expected)
		)
	}

	/****************************************************************************************/

	test_wrapFirstOctave_validInputChromaticWrapMixedOcts {
		var f = (
			expected: [
				[0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11],
				["C", "D", "D", "E", "E", "F", "G", "G", "A", "A", "B", "C"],
				['P5', 'm13', 'M6', 'm14', 'M7', 'P1', 'm2', 'M9', 'm3', 'M10', 'P4', 'd12']
			],
			midiNotesArr:   [5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16],
			noteLettersArr: ["F", "G", "G", "A", "A", "B", "C", "C", "D", "D", "E", "E"],
			intervalsArr:   ['P1', 'm2', 'M9', 'm3', 'M10', 'P4', 'd12', 'P5', 'm13', 'M6', 'm14', 'M7']
		);

		this.assertEquals(
			MERange.wrapFirstOctave(f.midiNotesArr, f.noteLettersArr, f.intervalsArr),
			f.expected,
			"Testing valid MIDI notes array: %, note letters array: %, intervals array: %. Should return %.".format(f.midiNotesArr, f.noteLettersArr, f.intervalsArr, f.expected)
		)
	}

	/****************************************************************************************/

	test_extendMidiRange_validInputChromatic {
		var f = (expected: (0..127), midiNotesArr: (0..11));

		this.assertEquals(
			MERange.extendMidiRange(f.midiNotesArr),
			f.expected,
			"Testing valid MIDI notes array: %. Should return %.".format(f.midiNotesArr, f.expected)
		);
	}

	/****************************************************************************************/

	test_extendMidiRange_validInputSingleInterval {
		var f = (
			expected: [0, 7, 12, 19, 24, 31, 36, 43, 48, 55, 60, 67, 72, 79, 84, 91, 96, 103, 108, 115, 120, 127],
			midiNotesArr: [0, 7]
		);

		this.assertEquals(
			MERange.extendMidiRange(f.midiNotesArr),
			f.expected,
			"Testing valid MIDI notes array: %. Should return %.".format(f.midiNotesArr, f.expected)
		);
	}

	/****************************************************************************************/

	test_wrapAndExtend_validInputFMaj7th {
		var f = (
			expected: [
				[0, 4, 5, 9, 12, 16, 17, 21, 24, 28, 29, 33, 36, 40, 41, 45, 48, 52, 53, 57, 60, 64, 65, 69, 72, 76, 77, 81, 84, 88, 89, 93, 96, 100, 101, 105, 108, 112, 113, 117, 120, 124, 125],
				["C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F", "A", "C", "E", "F"],
				['P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1', 'M3', 'P5', 'M7', 'P1']
			],
			midiNotesArr:   [5, 9, 12, 16],
			noteLettersArr: ["F", "A", "C", "E"],
			intervalsArr:   ['P1', 'M3', 'P5', 'M7']
		);

		this.assertEquals(
			MERange.wrapAndExtend(f.midiNotesArr, f.noteLettersArr, f.intervalsArr),
			f.expected,
			"Testing valid MIDI notes array: %, note letters array: %, intervals array: %. Should return %.".format(f.midiNotesArr, f.noteLettersArr, f.intervalsArr, f.expected)
		);
	}
}