package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p3a {
    public Object[] a;
    public int b;
    public n3a c;

    public p3a(int i) {
        this.a = i == 0 ? rka.a : new Object[i];
    }

    public final void a(int i, Object obj) {
        int i2;
        if (i < 0 || i > (i2 = this.b)) {
            p7b.p0("Index " + i + " must be in 0.." + this.b);
            throw null;
        }
        int i3 = i2 + 1;
        Object[] objArr = this.a;
        if (objArr.length < i3) {
            o(i3, objArr);
        }
        Object[] objArr2 = this.a;
        int i4 = this.b;
        if (i != i4) {
            ze0.z0(i + 1, i, i4, objArr2, objArr2);
        }
        objArr2[i] = obj;
        this.b++;
    }

    public final void b(Object obj) {
        int i = this.b + 1;
        Object[] objArr = this.a;
        if (objArr.length < i) {
            o(i, objArr);
        }
        Object[] objArr2 = this.a;
        int i2 = this.b;
        objArr2[i2] = obj;
        this.b = i2 + 1;
    }

    public final void c(p3a p3aVar) {
        p3aVar.getClass();
        if (p3aVar.j()) {
            return;
        }
        int i = this.b + p3aVar.b;
        Object[] objArr = this.a;
        if (objArr.length < i) {
            o(i, objArr);
        }
        ze0.z0(this.b, 0, p3aVar.b, p3aVar.a, this.a);
        this.b += p3aVar.b;
    }

    public final void d(List list) {
        if (list.isEmpty()) {
            return;
        }
        int i = this.b;
        int size = list.size() + i;
        Object[] objArr = this.a;
        if (objArr.length < size) {
            o(size, objArr);
        }
        Object[] objArr2 = this.a;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            objArr2[i2 + i] = list.get(i2);
        }
        this.b = list.size() + this.b;
    }

    public final void e() {
        ze0.H0(0, this.b, null, this.a);
        this.b = 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p3a) {
            p3a p3aVar = (p3a) obj;
            int i = p3aVar.b;
            int i2 = this.b;
            if (i == i2) {
                Object[] objArr = this.a;
                Object[] objArr2 = p3aVar.a;
                u47 u47VarB0 = zsk.b0(0, i2);
                int i3 = u47VarB0.q;
                int i4 = u47VarB0.t;
                if (i3 > i4) {
                    return true;
                }
                while (e77.i(objArr[i3], objArr2[i3])) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final boolean f(Object obj) {
        return i(obj) >= 0;
    }

    public final Object g() {
        if (!j()) {
            return this.a[0];
        }
        p7b.q0("ObjectList is empty.");
        throw null;
    }

    public final Object h(int i) {
        if (i >= 0 && i < this.b) {
            return this.a[i];
        }
        q(i);
        throw null;
    }

    public final int hashCode() {
        Object[] objArr = this.a;
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final int i(Object obj) {
        Object[] objArr = this.a;
        int i = 0;
        if (obj == null) {
            int i2 = this.b;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int i3 = this.b;
        while (i < i3) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final boolean j() {
        return this.b == 0;
    }

    public final boolean k() {
        return this.b != 0;
    }

    public final boolean l(Object obj) {
        int i = i(obj);
        if (i < 0) {
            return false;
        }
        m(i);
        return true;
    }

    public final Object m(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            q(i);
            throw null;
        }
        Object[] objArr = this.a;
        Object obj = objArr[i];
        if (i != i2 - 1) {
            ze0.z0(i, i + 1, i2, objArr, objArr);
        }
        int i3 = this.b - 1;
        this.b = i3;
        objArr[i3] = null;
        return obj;
    }

    public final void n(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.b) || i2 < 0 || i2 > i3) {
            int i4 = this.b;
            StringBuilder sbS = cg5.s(i, i2, "Start (", ") and end (", ") must be in 0..");
            sbS.append(i4);
            p7b.p0(sbS.toString());
            throw null;
        }
        if (i2 < i) {
            p7b.n0("Start (" + i + ") is more than end (" + i2 + ")");
            throw null;
        }
        if (i2 != i) {
            if (i2 < i3) {
                Object[] objArr = this.a;
                ze0.z0(i, i2, i3, objArr, objArr);
            }
            int i5 = this.b;
            int i6 = i5 - (i2 - i);
            ze0.H0(i6, i5, null, this.a);
            this.b = i6;
        }
    }

    public final void o(int i, Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, (length * 3) / 2)];
        ze0.z0(0, 0, length, objArr, objArr2);
        this.a = objArr2;
    }

    public final Object p(int i, Object obj) {
        if (i < 0 || i >= this.b) {
            q(i);
            throw null;
        }
        Object[] objArr = this.a;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final void q(int i) {
        p7b.p0("Index " + i + " must be in 0.." + (this.b - 1));
        throw null;
    }

    public final String toString() {
        o69 o69Var = new o69((Object) this, (byte) 7);
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            sb.append((CharSequence) o69Var.j(obj));
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ p3a() {
        this(16);
    }
}
