package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class av3 extends dib {
    public final List t;
    public final yb3 u;
    public Object v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av3(Object obj, List list, Object obj2, yb3 yb3Var) {
        super(obj);
        list.getClass();
        obj2.getClass();
        this.t = list;
        this.u = yb3Var;
        this.v = obj2;
    }

    @Override // defpackage.dib
    public final Object a(ja3 ja3Var, Object obj) {
        this.w = 0;
        obj.getClass();
        this.v = obj;
        return c(ja3Var);
    }

    @Override // defpackage.dib
    public final Object b() {
        return this.v;
    }

    @Override // defpackage.dib
    public final Object c(ja3 ja3Var) {
        int i = this.w;
        if (i < 0) {
            return this.v;
        }
        if (i < this.t.size()) {
            return e(ja3Var);
        }
        this.w = -1;
        return this.v;
    }

    @Override // defpackage.dib
    public final Object d(ja3 ja3Var, Object obj) {
        obj.getClass();
        this.v = obj;
        return c(ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ja3 ja3Var) {
        zu3 zu3Var;
        Object objG;
        jc3 jc3Var;
        if (ja3Var instanceof zu3) {
            zu3Var = (zu3) ja3Var;
            int i = zu3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zu3Var.x = i - Integer.MIN_VALUE;
            } else {
                zu3Var = new zu3(this, ja3Var);
            }
        } else {
            zu3Var = new zu3(this, ja3Var);
        }
        Object obj = zu3Var.v;
        int i2 = zu3Var.x;
        if (i2 != 0 && i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        do {
            int i3 = this.w;
            if (i3 != -1) {
                List list = this.t;
                if (i3 >= list.size()) {
                    this.w = -1;
                } else {
                    vt5 vt5Var = (vt5) list.get(i3);
                    this.w = i3 + 1;
                    Object obj2 = this.v;
                    zu3Var.x = 1;
                    objG = vt5Var.g(this, obj2, zu3Var);
                    jc3Var = jc3.q;
                }
            }
            return this.v;
        } while (objG != jc3Var);
        return jc3Var;
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.u;
    }
}
