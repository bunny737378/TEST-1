package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class njg extends dib {
    public final List t;
    public final mjg u;
    public Object v;
    public final ja3[] w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public njg(Object obj, Object obj2, List list) {
        super(obj2);
        obj.getClass();
        list.getClass();
        this.t = list;
        this.u = new mjg(this);
        this.v = obj;
        this.w = new ja3[list.size()];
        this.x = -1;
    }

    @Override // defpackage.dib
    public final Object a(ja3 ja3Var, Object obj) {
        this.y = 0;
        if (this.t.size() == 0) {
            return obj;
        }
        obj.getClass();
        this.v = obj;
        if (this.x < 0) {
            return c(ja3Var);
        }
        ds.r("Already started");
        return null;
    }

    @Override // defpackage.dib
    public final Object b() {
        return this.v;
    }

    @Override // defpackage.dib
    public final Object c(ja3 ja3Var) {
        Object obj;
        int i = this.y;
        int size = this.t.size();
        jc3 jc3Var = jc3.q;
        if (i == size) {
            obj = this.v;
        } else {
            ja3Var.getClass();
            int i2 = this.x + 1;
            this.x = i2;
            ja3[] ja3VarArr = this.w;
            ja3VarArr[i2] = ja3Var;
            if (e(true)) {
                int i3 = this.x;
                if (i3 < 0) {
                    ds.r("No more continuations to resume");
                    return null;
                }
                this.x = i3 - 1;
                ja3VarArr[i3] = null;
                obj = this.v;
            } else {
                obj = jc3Var;
            }
        }
        if (obj == jc3Var) {
            ja3Var.getClass();
        }
        return obj;
    }

    @Override // defpackage.dib
    public final Object d(ja3 ja3Var, Object obj) {
        obj.getClass();
        this.v = obj;
        return c(ja3Var);
    }

    public final boolean e(boolean z) {
        vt5 vt5Var;
        Object obj;
        mjg mjgVar;
        do {
            int i = this.y;
            List list = this.t;
            if (i == list.size()) {
                if (z) {
                    return true;
                }
                f(this.v);
                return false;
            }
            this.y = i + 1;
            vt5Var = (vt5) list.get(i);
            try {
                obj = this.v;
                mjgVar = this.u;
                vt5Var.getClass();
                obj.getClass();
                mjgVar.getClass();
                bki.h(3, vt5Var);
            } catch (Throwable th) {
                f(new acd(th));
                return false;
            }
        } while (vt5Var.g(this, obj, mjgVar) != jc3.q);
        return false;
    }

    public final void f(Object obj) {
        int i = this.x;
        if (i < 0) {
            ds.r("No more continuations to resume");
            return;
        }
        ja3[] ja3VarArr = this.w;
        ja3 ja3VarJ = ja3VarArr[i];
        ja3VarJ.getClass();
        int i2 = this.x;
        this.x = i2 - 1;
        ja3VarArr[i2] = null;
        ac3 ac3Var = (ac3) ja3VarJ.s().R(xe8.L);
        if (!(ac3Var instanceof ac3) || ac3Var.h0(ja3VarJ.s())) {
            ja3VarJ = ayc.J(ja3VarJ);
        }
        Throwable thA = dcd.a(obj);
        if (thA == null) {
            ja3VarJ.f(obj);
        } else {
            try {
                thA.getCause();
            } catch (Throwable unused) {
            }
            ja3VarJ.f(new acd(thA));
        }
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.u.s();
    }
}
