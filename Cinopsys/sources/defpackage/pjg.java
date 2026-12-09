package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class pjg extends wr9 {
    public final Object q;
    public final Object t;
    public final Object[] u;
    public final PointerInputEventHandler v;

    public pjg(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj = (i & 1) != 0 ? null : obj;
        obj2 = (i & 2) != 0 ? null : obj2;
        objArr = (i & 4) != 0 ? null : objArr;
        this.q = obj;
        this.t = obj2;
        this.u = objArr;
        this.v = pointerInputEventHandler;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new vjg(this.q, this.t, this.u, this.v);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        vjg vjgVar = (vjg) rr9Var;
        Object obj = vjgVar.G;
        Object obj2 = this.q;
        boolean z = !e77.i(obj, obj2);
        vjgVar.G = obj2;
        Object obj3 = vjgVar.H;
        Object obj4 = this.t;
        if (!e77.i(obj3, obj4)) {
            z = true;
        }
        vjgVar.H = obj4;
        Object[] objArr = vjgVar.I;
        Object[] objArr2 = this.u;
        if (objArr != null && objArr2 == null) {
            z = true;
        }
        if (objArr == null && objArr2 != null) {
            z = true;
        }
        if (objArr != null && objArr2 != null && !Arrays.equals(objArr2, objArr)) {
            z = true;
        }
        vjgVar.I = objArr2;
        Class<?> cls = vjgVar.J.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.v;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            vjgVar.v1();
        }
        vjgVar.J = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pjg)) {
            return false;
        }
        pjg pjgVar = (pjg) obj;
        if (!e77.i(this.q, pjgVar.q) || !e77.i(this.t, pjgVar.t)) {
            return false;
        }
        Object[] objArr = pjgVar.u;
        Object[] objArr2 = this.u;
        if (objArr2 != null) {
            if (objArr == null || !Arrays.equals(objArr2, objArr)) {
                return false;
            }
        } else if (objArr != null) {
            return false;
        }
        return this.v == pjgVar.v;
    }

    public final int hashCode() {
        Object obj = this.q;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.t;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.u;
        return this.v.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }
}
