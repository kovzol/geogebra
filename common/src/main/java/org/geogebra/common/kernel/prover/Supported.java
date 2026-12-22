package org.geogebra.common.kernel.prover;

import static org.geogebra.common.euclidian.EuclidianConstants.*;

/**
 * A database that keeps up-to-date which prover engine has support for which algos.
 */
public class Supported {

	/**
	 * Level of support.
	 * @param engine The prover engine.
	 * @param mode The algorithm or mode.
	 * @return 1 if fully supported, 0 if unsupported, other real numbers mean incomplete support.
	 */
	public static double supported(String engine, int mode) {

		/*
		 * For locus equation and envelope computations, there is at least partial support
		 * in all provers, since Botana's method jumps in.
		 */
		switch (mode) {
		case MODE_LOCUS_EQUATION:
		case MODE_ENVELOPE:
			return 0.5;
		}

		/*
		 * For proving, at the moment, in most cases, Botana's method jumps in for Auto,
		 * except if Recio's method can solve the problem quickly.
		 * Since Botana's method covers all the modes, this actually means
		 * that Auto and Botana can cover the same modes.
		 */
		if ("Auto".equalsIgnoreCase(engine) || "Botana".equalsIgnoreCase(engine)) {
			switch(mode) {
			case MODE_PARALLEL:
			case MODE_ANGULAR_BISECTOR:
			case MODE_ORTHOGONAL:
			case MODE_POINT:
			case MODE_LINE_BISECTOR:
			case MODE_INTERSECT:
			case MODE_MIDPOINT:
			case MODE_SEGMENT:
			case MODE_JOIN:
			case MODE_VECTOR:
			case MODE_VECTOR_FROM_POINT:
			case MODE_RAY:
			case MODE_CIRCLE_TWO_POINTS:
			case MODE_CIRCLE_THREE_POINTS:
			case MODE_INCIRCLE:
			case MODE_INCIRCLE_CENTER:
			case MODE_DISCOVER:
			case MODE_MIRROR_AT_POINT:
			case MODE_MIRROR_AT_LINE:
			case MODE_MIRROR_AT_CIRCLE:
			case MODE_TRANSLATE_BY_VECTOR:
				return 1;
			case MODE_TANGENTS:
			case MODE_POINT_ON_OBJECT:
			case MODE_POLYGON:
			case MODE_REGULAR_POLYGON:
			case MODE_POLYLINE:
			case MODE_SEMICIRCLE:
			case MODE_ELLIPSE_THREE_POINTS:
			case MODE_PARABOLA:
			case MODE_HYPERBOLA_THREE_POINTS:
			case MODE_ANGLE:
			case MODE_RELATION:
			case MODE_ROTATE_BY_ANGLE:
			case MODE_DILATE_FROM_POINT:
			case MODE_SLIDER:
			case MODE_CIRCLE_POINT_RADIUS:
				return 0.5;
			}
		}

		if ("CNI".equalsIgnoreCase(engine)) {
			switch(mode) {
			case MODE_PARALLEL:
			case MODE_ANGULAR_BISECTOR:
			case MODE_ORTHOGONAL:
			case MODE_POINT:
			case MODE_LINE_BISECTOR:
			case MODE_INTERSECT:
			case MODE_MIDPOINT:
			case MODE_SEGMENT:
			case MODE_JOIN:
			case MODE_VECTOR:
			case MODE_VECTOR_FROM_POINT:
			case MODE_RAY:
			case MODE_CIRCLE_TWO_POINTS:
			case MODE_CIRCLE_THREE_POINTS:
			case MODE_INCIRCLE:
			case MODE_INCIRCLE_CENTER:
			case MODE_DISCOVER:
			case MODE_MIRROR_AT_POINT:
			case MODE_MIRROR_AT_LINE:
			case MODE_TRANSLATE_BY_VECTOR:
				return 1;
			case MODE_POINT_ON_OBJECT:
			case MODE_POLYGON:
			case MODE_REGULAR_POLYGON:
			case MODE_POLYLINE:
			case MODE_SEMICIRCLE:
			case MODE_ANGLE:
			case MODE_RELATION:
			case MODE_ROTATE_BY_ANGLE:
				return 0.5;
			}
		}

		if ("Recio".equalsIgnoreCase(engine)) {
			switch(mode) {
			case MODE_PARALLEL:
			case MODE_ORTHOGONAL:
			case MODE_POINT:
			case MODE_LINE_BISECTOR:
			case MODE_INTERSECT:
			case MODE_MIDPOINT:
			case MODE_SEGMENT:
			case MODE_JOIN:
			case MODE_VECTOR:
			case MODE_VECTOR_FROM_POINT:
			case MODE_RAY:
			case MODE_DISCOVER:
				return 1;
			case MODE_POINT_ON_OBJECT:
			case MODE_POLYGON:
			case MODE_POLYLINE:
			case MODE_RELATION:
				return 0.5;
			}
		}

		return 0;
	}
}
