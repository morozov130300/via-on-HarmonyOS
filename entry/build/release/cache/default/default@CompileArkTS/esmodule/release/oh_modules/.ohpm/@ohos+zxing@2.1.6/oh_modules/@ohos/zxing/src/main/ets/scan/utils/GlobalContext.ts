/*
 * Copyright (c) 2023 Huawei Device Co., Ltd.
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
export class GlobalContext {
    private constructor() {
    }
    private static instance: GlobalContext;
    private _objects = new Map<string, Object>();
    /**
     * 获取全局上下文单例。
     * @returns GlobalContext 单例
     */
    public static getContext(): GlobalContext {
        if (!GlobalContext.instance) {
            GlobalContext.instance = new GlobalContext();
        }
        return GlobalContext.instance;
    }
    /**
     * 根据 key 获取全局对象。
     * @param value 键名
     * @returns 对应的对象，不存在时返回 undefined
     */
    getObject(value: string): Object {
        return this._objects.get(value);
    }
    /**
     * 设置全局对象。
     * @param key 键名
     * @param objectClass 要存储的对象
     */
    setObject(key: string, objectClass: Object): void {
        this._objects.set(key, objectClass);
    }
    /**
     * 删除全局对象。
     * @param key 键名
     * @returns 是否删除成功
     */
    deleteObject(key: string): boolean {
        return this._objects.delete(key);
    }
    /**
     * 判断键是否存在。
     * @param key 键名
     * @returns 是否存在
     */
    hasObject(key: string): boolean {
        return this._objects.has(key);
    }
    /**
     * 清空所有全局对象。
     */
    clear(): void {
        this._objects.clear();
    }
}
