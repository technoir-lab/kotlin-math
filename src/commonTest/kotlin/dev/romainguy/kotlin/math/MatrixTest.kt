/*
 * Copyright (C) 2017 Romain Guy
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.romainguy.kotlin.math

import kotlin.math.absoluteValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class MatrixTest {
    @Test
    fun mat2Multiplication() {
        val a = Mat2.of(1.0f, 2.0f, 3.0f, 4.0f)
        val b = Mat2.of(2.0f, 0.0f, 1.0f, 2.0f)
        assertEquals(Mat2.of(4.0f, 4.0f, 10.0f, 8.0f), a * b)
    }

    @Test
    fun mat3Multiplication() {
        val a = Mat3.of(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f)
        val b = Mat3.of(2.0f, 0.0f, 1.0f, 2.0f, 3.0f, 1.0f, 2.0f, 0.0f, 1.0f)
        assertEquals(
            Mat3.of(12.0f, 6.0f, 6.0f, 30.0f, 15.0f, 15.0f, 48.0f, 24.0f, 24.0f),
            a * b,
        )
    }

    @Test
    fun mat4Multiplication() {
        val a = Mat4.of(
             1.0f,  2.0f,  3.0f,  4.0f,
             5.0f,  6.0f,  7.0f,  8.0f,
             9.0f, 10.0f, 11.0f, 12.0f,
            13.0f, 14.0f, 15.0f, 16.0f,
        )
        val b = Mat4.of(
            2.0f, 0.0f, 1.0f, 2.0f,
            1.0f, 1.0f, 2.0f, 0.0f,
            2.0f, 1.0f, 2.0f, 2.0f,
            0.0f, 1.0f, 1.0f, 2.0f,
        )
        assertEquals(
            Mat4.of(
                10.0f,  9.0f, 15.0f, 16.0f,
                30.0f, 21.0f, 39.0f, 40.0f,
                50.0f, 33.0f, 63.0f, 64.0f,
                70.0f, 45.0f, 87.0f, 88.0f,
            ),
            a * b
        )
    }

    @Test
    fun mat3Identity() {
        assertEquals(
            Mat3(
                Float3(1f, 0f, 0f),
                Float3(0f, 1f, 0f),
                Float3(0f, 0f, 1f),
            ),
            Mat3.identity()
        )
    }

    @Test
    fun mat3OfFailsIfLessThan9Arguments() {
        assertFailsWith<IllegalArgumentException> {
            Mat3.of(*8.floatArray())
        }
    }

    @Test
    fun mat3Of() {
        assertEquals(MAT_3, Mat3.of(*9.floatArray()))
    }

    @Test
    fun mat4Identity() {
        assertEquals(
            Mat4(
                Float4(1f, 0f, 0f, 0f),
                Float4(0f, 1f, 0f, 0f),
                Float4(0f, 0f, 1f, 0f),
                Float4(0f, 0f, 0f, 1f),
            ),
            Mat4.identity()
        )
    }

    @Test
    fun mat4OfFailsIfLessThan16Arguments() {
        assertFailsWith<IllegalArgumentException> {
            Mat4.of(*15.floatArray())
        }
    }

    @Test
    fun mat4Of() {
        assertEquals(MAT_4, Mat4.of(*16.floatArray()))
    }

    @Test
    fun equalMat3() {
        assertEquals(
            Mat3(
                Float3(0.01f, 0.011f, 0.009f),
                Float3(0.011f, 0.012f, 0.009f),
                Float3(0.0123f, 0.0112f, 0.0132f)
            ).equals(
                0.01555f,
                0.01f
            ),
            true
        )
    }

    @Test
    fun transposeMat3() {
        assertEquals(
            Mat3(
                Float3(1f, 2f, 3f),
                Float3(4f, 5f, 6f),
                Float3(7f, 8f, 9f)
            ),
            transpose(MAT_3)
        )
    }

    @Test
    fun transposeMat3OfIdentityIsIdentity() {
        assertEquals(transpose(Mat3.identity()), Mat3.identity())
    }

    @Test
    fun inverseMat3() {
        assertEquals(
            Mat3(
                Float3(0f, 1f, 0f),
                Float3(-2f, 1f, 1f),
                Float3(2f, -2f, 0f)
            ),
            inverse(Mat3(
                Float3(1f, 0f, 0.5f),
                Float3(1f, 0f, 0f),
                Float3(1f, 1f, 1f)
            ))
        )
    }

    @Test
    fun inverseMat3OfIdentityIsIdentity() {
        assertEquals(Mat3.identity(), inverse(Mat3.identity()))
    }

    @Test
    fun scaleFloat3() {
        assertEquals(Mat4.identity(), scale(Float3(1f, 1f, 1f)))
    }

    @Test
    fun scaleMat4() {
        assertEquals(
            Mat4(
                Float4(2f, 0f, 0f, 0f),
                Float4(0f, 4f, 0f, 0f),
                Float4(0f, 0f, 6f, 0f),
                Float4(0f, 0f, 0f, 1f)
            ),
            scale(Mat4(
                Float4(2f, 0f, 0f, 0f),
                Float4(4f, 0f, 0f, 0f),
                Float4(6f, 0f, 0f, 0f),
                Float4(0f, 0f, 0f, 0f)
            ))
        )
    }

    @Test
    fun translationFloat3() {
        assertEquals(
            Mat4(
                Float4(1f, 0f, 0f, 0f),
                Float4(0f, 1f, 0f, 0f),
                Float4(0f, 0f, 1f, 0f),
                Float4(1f, 2f, 3f, 1f),
            ),
            translation(Float3(1f, 2f, 3f))
        )
    }

    @Test
    fun translationMat4() {
        assertEquals(
            Mat4(
                Float4(1f, 0f, 0f, 0f),
                Float4(0f, 1f, 0f, 0f),
                Float4(0f, 0f, 1f, 0f),
                Float4(4f, 8f, 12f, 1f),
            ),
            translation(MAT_4)
        )
    }

    @Test
    fun inverseMat4OfIdentityIsIdentity() {
        assertEquals(Mat4.identity(), inverse(Mat4.identity()))
    }

    @Test
    fun inverseMat4() {
        assertEquals(
            Mat4(
                Float4( 1f,  0f, 0f,  0f),
                Float4(-1f,  1f, 0f,  0f),
                Float4( 4f, -4f, 1f, -2f),
                Float4(-2f,  2f, 0f,  1f)

            ),
            inverse(Mat4(
                Float4(1f,  0f, 0f, 0f),
                Float4(1f,  1f, 0f, 0f),
                Float4(0f,  0f, 1f, 2f),
                Float4(0f, -2f, 0f, 1f),
            ))
        )
    }

    @Test
    fun floatArrayColumn() {
        assertArrayEquals(
            floatArrayOf(
                1f, 2f, 3f, 4f,
                4f, 5f, 6f, 7f,
                8f, 9f, 10f, 11f,
                12f, 13f, 14f, 15f
            ),
            Mat4(
                Float4(1f, 2f, 3f, 4f),
                Float4(4f, 5f, 6f, 7f),
                Float4(8f, 9f, 10f, 11f),
                Float4(12f, 13f, 14f, 15f)
            ).toFloatArrayColumn()
        )
    }

    @Test
    fun inverseNonInvertibleMat4() {
        val expected = Mat4(
            Float4(Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NaN, Float.NaN),
            Float4(Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NaN, Float.NaN),
            Float4(Float.NaN,               Float.NaN,               Float.NaN, Float.NaN),
            Float4(Float.NaN,               Float.NaN,               Float.NaN, Float.NaN),
        )

        val actual = inverse(Mat4(
            Float4(1f, 1f, 0f, 0f),
            Float4(1f, 1f, 0f, 0f),
            Float4(0f, 0f, 1f, 2f),
            Float4(0f, 0f, 0f, 1f)
        ))

        // In Kotlin/Native NaN != NaN, unless checking content equality
        assertTrue(expected.toFloatArray() contentEquals actual.toFloatArray())
    }

    @Test
    fun rotationFloat3() {
        assertArrayEquals(
            Mat4(
                Float4(0.9980f, 0.0523f, -0.0349f, 0f),
                Float4(-0.0517f, 0.9985f, 0.0174f, 0f),
                Float4(0.0358f, -0.0156f, 0.9992f, 0f),
                Float4(0f, 0f, 0f, 1f)
            ).toFloatArray(),
            rotation(Float3(radians(1f), radians(2f), radians(3f))).toFloatArray()
        )
    }

    @Test
    fun rotationMat4() {
        assertArrayEquals(
            Mat4(
                Float4(0.0966f, 0.4833f, 0.87f, 0f),
                Float4(0.169f, 0.507f, 0.8451f, 0f),
                Float4(0.2242f, 0.5232f, 0.8221f, 0f),
                Float4(0f, 0f, 0f, 1f)
            ).toFloatArray(),
            rotation(MAT_4).toFloatArray()
        )
    }

    @Test
    fun rotationEulerXYZ() {
        assertArrayEquals(
                Mat4(
                    Float4(0.9980f, 0.0529f, -0.0339f, 0f),
                    Float4(-0.0523f, 0.9984f, 0.0192f, 0f),
                    Float4(0.0349f, -0.0174f, 0.9992f, 0f),
                    Float4(0f, 0f, 0f, 1f),
                ).toFloatArray(),
                rotation(Float3(radians(1f), radians(2f), radians(3f)), order = RotationsOrder.XYZ).toFloatArray()
        )
    }

    @Test
    fun rotationEulerZYX() {
        assertArrayEquals(
                Mat4(
                    Float4(0.9980f, 0.0523f, -0.0349f, 0f),
                    Float4(-0.0518f, 0.9985f, 0.0174f, 0f),
                    Float4(0.0358f, -0.0156f, 0.9992f, 0f),
                    Float4(0f, 0f, 0f, 1f),
                ).toFloatArray(),
                rotation(Float3(radians(1f), radians(2f), radians(3f)), order = RotationsOrder.ZYX).toFloatArray()
        )
    }

    @Test
    fun rotationAxisAngle() {
        assertArrayEquals(
            Mat4(
                Float4(1f, 5f, 1f, 0f),
                Float4(-1f, 4f, 7f, 0f),
                Float4(5f, 5f, 9f, 0f),
                Float4(0f, 0f, 0f, 1f)
            ).toFloatArray(),
            rotation(Float3(1f, 2f, 3f), HALF_PI).toFloatArray()
        )
    }

    @Test
    fun eulerXYZ() {
        assertArrayEquals(
            Float3(radians(10f), HALF_PI, 0f).toFloatArray(),
            eulerAngles(
                rotation(
                    Float3(radians(10f), HALF_PI, 0f)
                    , RotationsOrder.XYZ
                )
                , RotationsOrder.XYZ
            ).toFloatArray()
        )
    }

    @Test
    fun eulerZYX() {
        assertArrayEquals(
            // CQFD: That's why Quaternion exist
            Float3(0f, HALF_PI, radians(-10f)).toFloatArray(),
            eulerAngles(
                rotation(
                    Float3(radians(10f), HALF_PI, 0f)
                    , RotationsOrder.ZYX
                )
                , RotationsOrder.ZYX
            ).toFloatArray()
        )
    }

    @Test
    fun eulerXYZRotation() {
        assertArrayEquals(
            Float3(radians(1f), radians(2f), radians(3f)).toFloatArray(),
            eulerAngles(
                Mat4(
                    Float4(0.9980212f, 0.0529362f, -0.0339330f),
                    Float4(-0.0523041f, 0.9984456f, 0.0192547f),
                    Float4(0.0348995f, -0.0174418f, 0.9992386f)
                ),
                RotationsOrder.XYZ
            ).toFloatArray()
        )
    }

    @Test
    fun eulerZYXRotation() {
        assertArrayEquals(
            Float3(radians(1f), radians(2f), radians(3f)).toFloatArray(),
            eulerAngles(
                Mat4(
                    Float4(0.9980212f, 0.0523041f, -0.0348995f),
                    Float4(-0.0517197f, 0.9985093f, 0.0174418f),
                    Float4(0.0357597f, -0.0156023f, 0.9992386f)
                ),
                RotationsOrder.ZYX
            ).toFloatArray()
        )
    }

    @Test
    fun rotationConstructorsUseRadians() {
        val axis = Float3(z = 1f)
        val point = Float4(x = 1f, w = 1f)
        val cases = listOf(
            0f to Float4(x = 1f, w = 1f),
            HALF_PI to Float4(y = 1f, w = 1f),
            -HALF_PI to Float4(y = -1f, w = 1f),
            PI to Float4(x = -1f, w = 1f),
            TWO_PI to Float4(x = 1f, w = 1f),
        )

        for ((angle, expected) in cases) {
            val matrices = listOf(rotation(axis, angle)) + RotationsOrder.entries.map { order ->
                rotation(Float3(z = angle), order)
            }

            for (matrix in matrices) {
                assertArrayEquals(expected.toFloatArray(), (matrix * point).toFloatArray())
            }
        }
    }

    @Test
    fun eulerOverloadsUseRadiansForEveryOrder() {
        val angles = Float3(0.25f, -0.4f, 0.6f)

        for (order in RotationsOrder.entries) {
            val matrix = rotation(angles, order)
            val scalarMatrix = rotation(angles[order.yaw], angles[order.pitch], angles[order.roll], order)
            val extracted = eulerAngles(matrix, order)
            val memberExtracted = matrix.toEulerAngles(order)

            assertMatEquals(scalarMatrix, matrix)
            assertArrayEquals(angles.toFloatArray(), extracted.toFloatArray())
            assertArrayEquals(angles.toFloatArray(), memberExtracted.toFloatArray())
        }
    }

    @Test
    fun matrixRotationPropertyReturnsRadians() {
        val matrix = rotation(Float3(z = HALF_PI))

        val angles = matrix.rotation

        assertArrayEquals(Float3(z = HALF_PI).toFloatArray(), angles.toFloatArray())
    }

    @Test
    fun matrixRotationPropertyReturnsRadiansAtSingularities() {
        for (direction in listOf(-1f, 1f)) {
            val matrix = Mat4(
                Float4(x = 1f),
                Float4(z = direction),
                Float4(y = -direction),
                Float4(w = 1f)
            )

            val angles = matrix.rotation

            assertEquals(HALF_PI, angles.x.absoluteValue, ABSOLUTE_TOLERANCE)
            assertEquals(0f, angles.y, ABSOLUTE_TOLERANCE)
            assertEquals(0f, angles.z, ABSOLUTE_TOLERANCE)
        }
    }

    @Test
    fun matrixRotationPropertyPreservesSingleAxisAngles() {
        val angle = radians(30f)
        val cases = listOf(
            Float3(x = angle),
            Float3(x = -angle),
            Float3(y = angle),
            Float3(y = -angle),
            Float3(z = angle),
            Float3(z = -angle),
            Float3(x = HALF_PI),
            Float3(x = -HALF_PI),
            Float3(y = HALF_PI),
            Float3(y = -HALF_PI),
        )

        for (expected in cases) {
            val angles = rotation(expected).rotation

            assertArrayEquals(expected.toFloatArray(), angles.toFloatArray())
        }
    }

    @Test
    fun matrixRotationPropertyReconstructsRotation() {
        val cases = listOf(
            Float3(0.25f, -0.4f, 0.6f),
            Float3(-1.2f, 0.9f, 2.5f),
            Float3(0.3f, HALF_PI, 0.8f),
            Float3(0.3f, -HALF_PI, 0.8f),
            Float3(HALF_PI, 0.5f, -0.7f),
            Float3(-HALF_PI, 0.5f, -0.7f),
        )

        for (angles in cases) {
            val expected = rotation(angles)
            val transform = translation(Float3(1f, 2f, 3f)) * expected * scale(Float3(2f, 3f, 4f))

            val reconstructed = rotation(transform.rotation)

            assertMatEquals(expected, reconstructed)
        }
    }

    @Test
    fun quaternion() {
        assertArrayEquals(
            normalize(Quaternion(1f, 2f, 3f, 1.0f)).toFloatArray(),
            quaternion(rotation(Quaternion(1f, 2f, 3f, 1.0f))).toFloatArray()
        )
    }

    @Test
    fun rotationQuaternion() {
        assertMatEquals(
            Mat4(
                Float4(-0.7333333f, 0.6666667f, 0.1333333f),
                Float4(-0.1333333f, -0.3333333f, 0.9333333f),
                Float4(0.6666667f, 0.6666667f, 0.3333333f)
            ),
            rotation(Quaternion(1f, 2f, 3f, 1f))
        )
    }

    @Test
    fun quaternionRotation() {
        assertArrayEquals(
            normalize(Quaternion(1f, 2f, 3f, 1.0f)).toFloatArray(),
            quaternion(
                Mat4(
                    Float4(-0.7333333f, 0.6666667f, 0.1333333f),
                    Float4(-0.1333333f, -0.3333333f, 0.9333333f),
                    Float4(0.6666667f, 0.6666667f, 0.3333333f)
                )
            ).toFloatArray()
        )
    }

    @Test
    fun normal() {
        assertArrayEquals(
            Mat4(
                Float4(0.0093f, 0.0357f, 0.0502f, 13.0f),
                Float4(0.0186f, 0.0428f, 0.0558f, 14.0f),
                Float4(0.0280f, 0.05f, 0.0614f, 15.0f),
                Float4(0.0373f, 0.0571f, 0.0670f, 16.0f),
            ).toFloatArray(),
            normal(MAT_4).toFloatArray()
        )
    }

    @Test
    fun lookAt() {
        val eye = Float3(1f, 2f, 3f)
        val target = Float3(9f, 5.5f, -2f)
        val up = Float3(3f, 4f, 5f)

        val result = lookAt(eye, target, up)

        assertMatEquals(lookAtRH(eye, target, up), result)
    }

    @Test
    fun lookAtDefaultsToZUp() {
        val eye = Float3(1f, 2f, 3f)
        val target = Float3(9f, 5.5f, -2f)
        val up = Float3(z = 1f)

        val view = lookAt(eye, target)
        val rightHandedView = lookAtRH(eye, target)
        val leftHandedView = lookAtLH(eye, target)

        assertMatEquals(lookAtRH(eye, target, up), view)
        assertMatEquals(view, rightHandedView)
        assertMatEquals(lookAtLH(eye, target, up), leftHandedView)
    }

    @Test
    fun lookAtRH() {
        val eye = Float3(1f, 2f, 3f)
        val target = Float3(9f, 5.5f, -2f)
        val up = Float3(3f, 4f, 5f)

        val result = lookAtRH(eye, target, up)

        assertMatEquals(
            Mat4(
                Float4(0.5360700f, 0.2837785f, -0.7950464f, 0.0f),
                Float4(-0.7862359f, 0.5107303f, -0.3478328f, 0.0f),
                Float4(0.3073468f, 0.8115568f, 0.4969040f, 0.0f),
                Float4(0.1143616f, -3.7399093f, 0.0f, 1.0f),
            ),
            result
        )
    }

    @Test
    fun lookAtLH() {
        val eye = Float3(1f, 2f, 3f)
        val target = Float3(9f, 5.5f, -2f)
        val up = Float3(3f, 4f, 5f)

        val result = lookAtLH(eye, target, up)

        assertMatEquals(
            Mat4(
                Float4(-0.5360700f, 0.2837785f, 0.7950464f, 0.0f),
                Float4(0.7862359f, 0.5107303f, 0.3478328f, 0.0f),
                Float4(-0.3073468f, 0.8115568f, -0.4969040f, 0.0f),
                Float4(-0.1143616f, -3.7399093f, 0.0f, 1.0f),
            ),
            result
        )
    }

    @Test
    fun lookAtTransformsWorldPointsToCameraSpace() {
        val eye = Float3(1f, -2f, 3f)
        val targets = listOf(
            eye + Float3(x = 5f),
            eye + Float3(y = -5f),
            eye + Float3(z = 5f),
            Float3(-4f, 3f, 1f),
        )
        val up = Float3(2f, 3f, 4f)

        for (target in targets) {
            val views = listOf(
                lookAt(eye, target, up) to -1f,
                lookAtRH(eye, target, up) to -1f,
                lookAtLH(eye, target, up) to 1f,
            )

            for ((view, direction) in views) {
                assertArrayEquals(
                    Float4(w = 1f).toFloatArray(),
                    (view * Float4(eye, 1f)).toFloatArray()
                )
                assertArrayEquals(
                    Float4(z = direction * length(target - eye), w = 1f).toFloatArray(),
                    (view * Float4(target, 1f)).toFloatArray()
                )
                assertEquals(1f, dot(view.x.xyz, view.y.xyz x view.z.xyz), ABSOLUTE_TOLERANCE)
            }
        }
    }

    @Test
    fun lookAtHandlesNearlyParallelUp() {
        val eye = Float3()
        val target = Float3(z = 1f)
        val up = Float3(y = 0.0001f, z = 1f)

        val rightHandedView = lookAtRH(eye, target, up)
        val leftHandedView = lookAtLH(eye, target, up)

        assertMatEquals(scale(Float3(-1f, 1f, -1f)), rightHandedView)
        assertMatEquals(Mat4(), leftHandedView)
    }

    @Test
    fun lookTowards() {
        val eye = Float3(1f, 2f, 3f)
        val forward = Float3(4.4f, -2.5f, 3f)
        val up = Float3(3f, 4f, 5f)

        val result = lookTowards(eye, forward, up)

        assertMatEquals(lookTowardsRH(eye, forward, up), result)
    }

    @Test
    fun lookTowardsDefaultsToZUp() {
        val eye = Float3(1f, 2f, 3f)
        val forward = Float3(4.4f, -2.5f, 3f)
        val up = Float3(z = 1f)

        val view = lookTowards(eye, forward)
        val rightHandedView = lookTowardsRH(eye, forward)
        val leftHandedView = lookTowardsLH(eye, forward)

        assertMatEquals(lookTowardsRH(eye, forward, up), view)
        assertMatEquals(view, rightHandedView)
        assertMatEquals(lookTowardsLH(eye, forward, up), leftHandedView)
    }

    @Test
    fun lookTowardsRH() {
        val eye = Float3(1f, 2f, 3f)
        val forward = Float3(4.4f, -2.5f, 3f)
        val up = Float3(3f, 4f, 5f)

        val result = lookTowardsRH(eye, forward, up)

        assertMatEquals(
            Mat4(
                Float4(-0.6549632f, 0.1079229f, -0.7479144f, 0.0f),
                Float4(-0.3475315f, 0.8358458f, 0.4249513f, 0.0f),
                Float4(0.6710031f, 0.5382513f, -0.5099416f, 0.0f),
                Float4(-0.6629831f, -3.3943683f, 1.4278365f, 1.0f),
            ),
            result
        )
    }

    @Test
    fun lookTowardsLH() {
        val eye = Float3(1f, 2f, 3f)
        val forward = Float3(4.4f, -2.5f, 3f)
        val up = Float3(3f, 4f, 5f)

        val result = lookTowardsLH(eye, forward, up)

        assertMatEquals(
            Mat4(
                Float4(0.6549632f, 0.1079229f, 0.7479144f, 0.0f),
                Float4(0.3475315f, 0.8358458f, -0.4249513f, 0.0f),
                Float4(-0.6710031f, 0.5382513f, 0.5099416f, 0.0f),
                Float4(0.6629831f, -3.3943683f, -1.4278365f, 1.0f),
            ),
            result
        )
    }

    @Test
    fun lookTowardsTransformsWorldSpaceToCameraSpace() {
        val eye = Float3(1f, -2f, 3f)
        val up = Float3(2f, 3f, 4f)
        val directions = listOf(
            Float3(x = 5f),
            Float3(y = -5f),
            Float3(z = 5f),
            Float3(-5f, 5f, -2f),
        )

        for (forward in directions) {
            val views = listOf(
                lookTowards(eye, forward, up) to -1f,
                lookTowardsRH(eye, forward, up) to -1f,
                lookTowardsLH(eye, forward, up) to 1f,
            )

            for ((view, direction) in views) {
                val cameraEye = view * Float4(eye, 1f)
                val cameraTarget = view * Float4(eye + forward, 1f)
                val cameraUp = view * Float4(up)

                assertArrayEquals(Float4(w = 1f).toFloatArray(), cameraEye.toFloatArray())
                assertArrayEquals(
                    Float4(z = direction * length(forward), w = 1f).toFloatArray(),
                    cameraTarget.toFloatArray()
                )
                assertEquals(0f, cameraUp.x, ABSOLUTE_TOLERANCE)
                assertTrue(cameraUp.y > 0f)
            }
        }
    }

    @Test
    fun lookTowardsInvertsCameraPose() {
        val eye = Float3(1f, -2f, 3f)
        val rotations = listOf(
            Float3(),
            Float3(0.3f, -0.7f, 1.1f),
            Float3(-2.5f, 0.4f, 0.2f),
            Float3(HALF_PI, 0f, PI),
        )

        for (angles in rotations) {
            val pose = translation(eye) * rotation(angles)
            // The up vector is a hint, so it may have any length and lean along the viewing direction
            val up = pose.up * 0.5f + pose.forward * 0.3f

            val rightHandedView = lookTowardsRH(eye, -pose.forward * 4f, up)
            val leftHandedView = lookTowardsLH(eye, pose.forward * 4f, up)

            for (view in listOf(rightHandedView, leftHandedView)) {
                assertMatEquals(Mat4.identity(), view * pose)
                assertMatEquals(Mat4.identity(), pose * view)
            }
        }
    }

    @Test
    fun lookAtMatchesLookTowardsForDirectionToTarget() {
        val eye = Float3(1f, 2f, 3f)
        val target = Float3(9f, 5.5f, -2f)
        val up = Float3(3f, 4f, 5f)

        assertMatEquals(lookTowards(eye, target - eye, up), lookAt(eye, target, up))
        assertMatEquals(lookTowardsRH(eye, target - eye, up), lookAtRH(eye, target, up))
        assertMatEquals(lookTowardsLH(eye, target - eye, up), lookAtLH(eye, target, up))
    }

    @Test
    fun perspective() {
        val result = perspective(fov = radians(60f), ratio = 2f, near = 0.1f, far = 100f)

        assertMatEquals(perspectiveRH(fov = radians(60f), ratio = 2f, near = 0.1f, far = 100f), result)
    }

    @Test
    fun perspectiveRH() {
        val result = perspectiveRH(fov = HALF_PI, ratio = 2f, near = 1f, far = 11f)

        assertMatEquals(
            Mat4(
                Float4(x = 0.5f),
                Float4(y = 1f),
                Float4(z = -1.1f, w = -1f),
                Float4(z = -1.1f)
            ),
            result
        )
    }

    @Test
    fun perspectiveLH() {
        val result = perspectiveLH(fov = HALF_PI, ratio = 2f, near = 1f, far = 11f)

        assertMatEquals(
            Mat4(
                Float4(x = 0.5f),
                Float4(y = 1f),
                Float4(z = 1.1f, w = 1f),
                Float4(z = -1.1f)
            ),
            result
        )
    }

    @Test
    fun perspectiveMapsFrustumCornersToZeroOneDepth() {
        val clippingPlanes = listOf(1f to 11f, 0.1f to 100f, 0.001f to 10000f, 10f to 1f)

        for ((near, far) in clippingPlanes) {
            val projections = listOf(
                perspective(HALF_PI, 2f, near, far) to -1f,
                perspectiveRH(HALF_PI, 2f, near, far) to -1f,
                perspectiveLH(HALF_PI, 2f, near, far) to 1f,
            )

            for ((projection, direction) in projections) {
                for ((distance, depth) in listOf(near to 0f, far to 1f)) {
                    for (x in listOf(-1f, 1f)) {
                        for (y in listOf(-1f, 1f)) {
                            val point = Float4(x * 2f * distance, y * distance, direction * distance, 1f)
                            val clip = projection * point
                            val ndc = clip.xyz / clip.w

                            assertEquals(distance, clip.w, ABSOLUTE_TOLERANCE)
                            assertArrayEquals(Float3(x, y, depth).toFloatArray(), ndc.toFloatArray())
                        }
                    }
                }
            }
        }
    }

    @Test
    fun perspectiveSupportsVeryLargeClippingDistances() {
        val clippingPlanes = listOf(
            2f to Float.MAX_VALUE,
            Float.MAX_VALUE to 2f,
            0.001f to Float.MAX_VALUE,
            Float.MAX_VALUE to 0.001f,
            1e20f to 1e30f,
            1e30f to 1e20f,
        )

        for ((near, far) in clippingPlanes) {
            val projections = listOf(
                perspective(HALF_PI, 1f, near, far) to -1f,
                perspectiveRH(HALF_PI, 1f, near, far) to -1f,
                perspectiveLH(HALF_PI, 1f, near, far) to 1f,
            )

            for ((projection, direction) in projections) {
                for ((distance, depth) in listOf(near to 0f, far to 1f)) {
                    val clip = projection * Float4(z = direction * distance, w = 1f)

                    assertEquals(depth, clip.z / clip.w, ABSOLUTE_TOLERANCE)
                }
            }
        }
    }

    @Test
    fun perspectiveClipsPointsOutsideDepthRange() {
        val projections = listOf(
            perspective(radians(60f), 1f, 1f, 10f) to -1f,
            perspectiveRH(radians(60f), 1f, 1f, 10f) to -1f,
            perspectiveLH(radians(60f), 1f, 1f, 10f) to 1f,
        )

        for ((projection, direction) in projections) {
            val beforeNear = projection * Float4(z = direction * 0.5f, w = 1f)
            val beyondFar = projection * Float4(z = direction * 20f, w = 1f)
            val behindCamera = projection * Float4(z = -direction, w = 1f)

            assertTrue(beforeNear.z < 0f)
            assertTrue(beyondFar.z > beyondFar.w)
            assertTrue(behindCamera.w < 0f)
        }
    }

    @Test
    fun perspectivePairsWithMatchingLookAtHandedness() {
        val eye = Float3(1f, -2f, 3f)
        val forward = Float3(0.6f, 0f, -0.8f)
        val target = eye + forward
        val near = 0.5f
        val far = 20f

        val viewProjections = listOf(
            perspective(radians(60f), 2f, near, far) * lookAt(eye, target),
            perspectiveRH(radians(60f), 2f, near, far) * lookAtRH(eye, target),
            perspectiveLH(radians(60f), 2f, near, far) * lookAtLH(eye, target),
        )

        for (viewProjection in viewProjections) {
            for ((distance, depth) in listOf(near to 0f, far to 1f)) {
                val clip = viewProjection * Float4(eye + forward * distance, 1f)
                val ndc = clip.xyz / clip.w

                assertEquals(distance, clip.w, ABSOLUTE_TOLERANCE)
                assertArrayEquals(Float3(z = depth).toFloatArray(), ndc.toFloatArray())
            }
        }
    }

    @Test
    fun ortho() {
        val result = ortho(l = 1f, r = 3f, b = 3f, t = 4f, n = 5f, f = 6f)

        assertMatEquals(orthoRH(l = 1f, r = 3f, b = 3f, t = 4f, n = 5f, f = 6f), result)
    }

    @Test
    fun orthoRH() {
        val result = orthoRH(l = 1f, r = 3f, b = 3f, t = 4f, n = 5f, f = 6f)

        assertMatEquals(
            Mat4(
                Float4(x = 1f),
                Float4(y = 2f),
                Float4(z = -1f),
                Float4(-2f, -7f, -5f, 1f)
            ),
            result
        )
    }

    @Test
    fun orthoLH() {
        val result = orthoLH(l = 1f, r = 3f, b = 3f, t = 4f, n = 5f, f = 6f)

        assertMatEquals(
            Mat4(
                Float4(x = 1f),
                Float4(y = 2f),
                Float4(z = 1f),
                Float4(-2f, -7f, -5f, 1f)
            ),
            result
        )
    }

    @Test
    fun orthoMapsVolumeCornersToZeroOneDepth() {
        val clippingPlanes = listOf(1f to 11f, 0.1f to 100f, -5f to 5f, 10f to 1f)

        for ((near, far) in clippingPlanes) {
            val projections = listOf(
                ortho(l = -2f, r = 6f, b = -1f, t = 3f, n = near, f = far) to -1f,
                orthoRH(l = -2f, r = 6f, b = -1f, t = 3f, n = near, f = far) to -1f,
                orthoLH(l = -2f, r = 6f, b = -1f, t = 3f, n = near, f = far) to 1f,
            )

            for ((projection, direction) in projections) {
                for ((distance, depth) in listOf(near to 0f, far to 1f)) {
                    for ((x, ndcX) in listOf(-2f to -1f, 6f to 1f)) {
                        for ((y, ndcY) in listOf(-1f to -1f, 3f to 1f)) {
                            val clip = projection * Float4(x, y, direction * distance, 1f)

                            assertArrayEquals(Float4(ndcX, ndcY, depth, 1f).toFloatArray(), clip.toFloatArray())
                        }
                    }
                }
            }
        }
    }

    @Test
    fun orthoPairsWithMatchingLookAtHandedness() {
        val eye = Float3(1f, -2f, 3f)
        val forward = Float3(0.6f, 0f, -0.8f)
        val target = eye + forward
        val near = 0.5f
        val far = 20f

        val viewProjections = listOf(
            ortho(l = -4f, r = 4f, b = -2f, t = 2f, n = near, f = far) * lookAt(eye, target),
            orthoRH(l = -4f, r = 4f, b = -2f, t = 2f, n = near, f = far) * lookAtRH(eye, target),
            orthoLH(l = -4f, r = 4f, b = -2f, t = 2f, n = near, f = far) * lookAtLH(eye, target),
        )

        for (viewProjection in viewProjections) {
            for ((distance, depth) in listOf(near to 0f, far to 1f)) {
                val clip = viewProjection * Float4(eye + forward * distance, 1f)

                assertArrayEquals(Float4(z = depth, w = 1f).toFloatArray(), clip.toFloatArray())
            }
        }
    }

    @Test
    fun angleFloat2() {
        assertEquals(
            angle(
                Float2(1.0f, 2.0f),
                Float2(5.0f, 3.0f)
            ),
            0.5667292175235064f,
            ABSOLUTE_TOLERANCE
        )
    }

    @Test
    fun angleFloat3() {
        assertEquals(
            angle(
                Float3(1.0f, 2.0f, 3.0f),
                Float3(6.0f, 4.0f, 5.0f)
            ),
            0.4880260934387042f,
            ABSOLUTE_TOLERANCE
        )
    }

    companion object {
        const val ABSOLUTE_TOLERANCE = 0.0001f

        private val MAT_3 = Mat3(
            Float3(1f, 4f, 7f),
            Float3(2f, 5f, 8f),
            Float3(3f, 6f, 9f)
        )
        private val MAT_4 = Mat4(
            Float4(1f, 5f, 9f, 13f),
            Float4(2f, 6f, 10f, 14f),
            Float4(3f, 7f, 11f, 15f),
            Float4(4f, 8f, 12f, 16f)
        )

        internal fun assertArrayEquals(expected: FloatArray, actual: FloatArray, delta: Float = ABSOLUTE_TOLERANCE) {
            assertEquals(expected.size, actual.size)
            assertTrue(
                expected.zip(actual).all { (a, b) -> (a - b).absoluteValue < delta },
                "Expected: ${expected.contentToString()}, but got: ${actual.contentToString()}"
            )
        }

        // Use it to display Mat4.toString() instead of FloatArray
        internal fun assertMatEquals(expected: Mat4, actual: Mat4, delta: Float = ABSOLUTE_TOLERANCE) {
            assertTrue(
                expected.equals(actual, delta),
                "\nExpected:\n${expected}\nbut got:\n${actual}"
            )
        }

        /**
         * @return a FloatArray containing n floats 1f,2f,...,n (float) where n
         * is the @receiver integer.
         */
        private fun Int.floatArray() = FloatArray(this) { (it + 1).toFloat() }
    }
}
