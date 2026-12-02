/*
 * Copyright 2026 DiffPlug
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.diffplug.spotless.generic;

import com.diffplug.spotless.annotations.Internal;

@Internal
public final class TrailingWhitespace {
	private TrailingWhitespace() {}

	/**
	 * Removes trailing ASCII whitespace using the line-ending behavior of the
	 * default Java regex end anchor, which also matches before a final Unicode
	 * line terminator.
	 */
	public static String remove(String text) {
		int end = text.length();
		if (end == 0) {
			return text;
		}
		char last = text.charAt(end - 1);
		if (last == '\u0085' || last == '\u2028' || last == '\u2029') {
			end--;
		}

		int start = end;
		while (start > 0 && isAsciiWhitespace(text.charAt(start - 1))) {
			start--;
		}
		return start == end ? text : text.substring(0, start) + text.substring(end);
	}

	private static boolean isAsciiWhitespace(char character) {
		return character == ' ' || (character >= '\t' && character <= '\r');
	}
}
