package com.github.pawelkrol.CommTest

import com.github.pawelkrol.CPU6502.ByteVal

import java.io.File
import java.net.URI.create

import scala.io.Codec.ISO8859
import scala.io.Source.{ fromFile, fromInputStream }
import scala.util.Using.resource

object MiscUtils {

  def hex2int(hex: String) = Integer.parseInt(hex, 16)

  def isHexDigit(digit: Char) =
    digit match {
      case hex if 0x30 to 0x39 contains hex => true // "0" .. "9"
      case hex if 0x41 to 0x46 contains hex => true // "A" .. "F"
      case hex if 0x61 to 0x66 contains hex => true // "a" .. "f"
      case _ => false
    }

  def readFile(file: File): List[Char] = {
    val fileName = file.getPath

    val source =
      if (fileName.startsWith("jar:") || fileName.startsWith("file:"))
        fromInputStream(create(normalisedFileName(fileName)).toURL.openStream)(using ISO8859)
      else
        fromFile(file)(using ISO8859)

    resource(source)(_.toList)
  }

  def normalisedFileName(fileName: String): String =
    if (fileName.startsWith("jar:") && !fileName.startsWith("jar:file:"))
      "jar:file:" + fileName.stripPrefix("jar:")
    else
      fileName

  def seq2addr(seq: Seq[ByteVal]) = (seq(0)() + (seq(1)() << 8)).toShort

  def string2int(string: String) = Integer.parseInt(string, 10)

  def word2nibbles(word: Short) = (word & 0xff, (word >> 8) & 0xff)
}
