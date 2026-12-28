import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class ChangePwState {
  private _contact: string | null = null;
  set contact(c: string | null) {
    this._contact = c;
  }
  get contact():string | null {
    return this._contact;
  }
  clear() {
    this._contact = null;
  }
}
