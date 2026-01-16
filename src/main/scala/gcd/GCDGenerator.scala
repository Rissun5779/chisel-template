package gcd
import chisel3._
import chisel3.stage.ChiselStage

object GCDGenerator extends App {
  (new ChiselStage).emitVerilog(new GCD, Array("--target-dir", "."))
}