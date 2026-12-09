package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u7k {
    public final eo3 a;
    public final nwf b;

    public u7k(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new nwf(eo3Var.b(), (byte) 4);
    }

    public static String c(int i, String str) {
        return cg5.k(i, "widget_", "_", str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, la3 la3Var) {
        o7k o7kVar;
        if (la3Var instanceof o7k) {
            o7kVar = (o7k) la3Var;
            int i2 = o7kVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o7kVar.y = i2 - Integer.MIN_VALUE;
            } else {
                o7kVar = new o7k(this, la3Var);
            }
        } else {
            o7kVar = new o7k(this, la3Var);
        }
        Object objV = o7kVar.w;
        int i3 = o7kVar.y;
        if (i3 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            o7kVar.v = i;
            o7kVar.y = 1;
            objV = bf3.v(rg5VarB, o7kVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = o7kVar.v;
            d26.N(objV);
        }
        String str = (String) tb2.j((t3a) objV, c(i, "calendar_mode"));
        return str == null ? "upcoming" : str;
    }

    public final nwf b() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(int i, la3 la3Var) {
        p7k p7kVar;
        if (la3Var instanceof p7k) {
            p7kVar = (p7k) la3Var;
            int i2 = p7kVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p7kVar.x = i2 - Integer.MIN_VALUE;
            } else {
                p7kVar = new p7k(this, la3Var);
            }
        } else {
            p7kVar = new p7k(this, la3Var);
        }
        Object obj = p7kVar.v;
        int i3 = p7kVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            b96 b96Var = new b96(this, i, ja3Var, (byte) 4);
            p7kVar.x = 1;
            Object objE = jn4.E(this.a, b96Var, p7kVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(int i, la3 la3Var, String str) {
        q7k q7kVar;
        if (la3Var instanceof q7k) {
            q7kVar = (q7k) la3Var;
            int i2 = q7kVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q7kVar.x = i2 - Integer.MIN_VALUE;
            } else {
                q7kVar = new q7k(this, la3Var);
            }
        } else {
            q7kVar = new q7k(this, la3Var);
        }
        Object obj = q7kVar.v;
        int i3 = q7kVar.x;
        if (i3 == 0) {
            d26.N(obj);
            g16 g16Var = new g16(this, i, str, (ja3) null);
            q7kVar.x = 1;
            Object objE = jn4.E(this.a, g16Var, q7kVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(int i, la3 la3Var) {
        r7k r7kVar;
        if (la3Var instanceof r7k) {
            r7kVar = (r7k) la3Var;
            int i2 = r7kVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r7kVar.x = i2 - Integer.MIN_VALUE;
            } else {
                r7kVar = new r7k(this, la3Var);
            }
        } else {
            r7kVar = new r7k(this, la3Var);
        }
        Object obj = r7kVar.v;
        int i3 = r7kVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            v1j v1jVar = new v1j(i, ja3Var, (byte) 2);
            r7kVar.x = 1;
            Object objE = jn4.E(this.a, v1jVar, r7kVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
