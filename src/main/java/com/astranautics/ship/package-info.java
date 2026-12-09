/**
 * Ship assembly and lightweight physics.
 *
 * <p>Planned system (original implementation, inspired by the <i>concept</i> of
 * Create / Create Aeronautics but written from scratch - neither mod is required):
 * <ul>
 *   <li>Assemble placed hull blocks into a ship entity.</li>
 *   <li>Simulate rigid-body motion (position, velocity, angular velocity) with a
 *       deliberately light solver so large battleships stay performant.</li>
 *   <li>Thrusters apply thrust; gravity and drag act on the whole ship.</li>
 * </ul>
 */
package com.astranautics.ship;
