package chipyard

import org.chipsalliance.cde.config.Config

class SmallBoomNoUARTConfig extends Config(
  new freechips.rocketchip.subsystem.WithAXI4MemDeinterleaver ++
  new chipyard.config.WithNoUART ++
  new SmallBoomV3Config)

class DualSmallBoomNoUARTConfig extends Config(
  new freechips.rocketchip.subsystem.WithAXI4MemDeinterleaver ++
  new chipyard.config.WithNoUART ++
  new DualSmallBoomV3Config)
