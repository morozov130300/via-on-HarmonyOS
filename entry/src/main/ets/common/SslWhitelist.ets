// 持久化位号保持稳定。ArkWeb 将过期和尚未生效统一报告为日期无效。
export const SSL_BIT_UNTRUSTED: number = 1
export const SSL_BIT_DATE_INVALID: number = 2
export const SSL_BIT_ID_MISMATCH: number = 8
export const SSL_BIT_INVALID: number = 32
export const SSL_SUPPORTED_MASK: number =
  SSL_BIT_UNTRUSTED | SSL_BIT_DATE_INVALID | SSL_BIT_ID_MISMATCH | SSL_BIT_INVALID
