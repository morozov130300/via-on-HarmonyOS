export const DL_STATE_PAUSED: number = 80
export const DL_STATE_WAIT_NET: number = 95

export function stateIsCompleted(state: number): boolean {
  return state >= 100 && state < 200
}

export function stateIsFailed(state: number): boolean {
  return state >= 200 && state < 300
}

export function stateIsPaused(state: number): boolean {
  return state === DL_STATE_PAUSED
}

export function stateIsWaiting(state: number): boolean {
  return state === DL_STATE_WAIT_NET
}

export function stateIsActive(state: number): boolean {
  return state > 0 && state < 100 && !stateIsPaused(state)
}
