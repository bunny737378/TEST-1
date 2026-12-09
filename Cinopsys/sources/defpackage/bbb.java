package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bbb {
    public static final qpb b = new qpb("pending_deep_link");
    public final eo3 a;

    public bbb(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        wab wabVar;
        if (la3Var instanceof wab) {
            wabVar = (wab) la3Var;
            int i = wabVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wabVar.x = i - Integer.MIN_VALUE;
            } else {
                wabVar = new wab(this, la3Var);
            }
        } else {
            wabVar = new wab(this, la3Var);
        }
        Object obj = wabVar.v;
        int i2 = wabVar.x;
        if (i2 == 0) {
            d26.N(obj);
            fv9 fv9Var = new fv9((byte) 4);
            wabVar.x = 1;
            Object objE = jn4.E(this.a, fv9Var, wabVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        zab zabVar;
        if (la3Var instanceof zab) {
            zabVar = (zab) la3Var;
            int i = zabVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zabVar.y = i - Integer.MIN_VALUE;
            } else {
                zabVar = new zab(this, la3Var);
            }
        } else {
            zabVar = new zab(this, la3Var);
        }
        Object objV = zabVar.w;
        int i2 = zabVar.y;
        eo3 eo3Var = this.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            bg9 bg9Var = new bg9(eo3Var.b(), (byte) 28);
            zabVar.y = 1;
            objV = bf3.v(bg9Var, zabVar);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = zabVar.v;
            d26.N(objV);
            return str;
        }
        d26.N(objV);
        String str2 = (String) objV;
        if (str2 != null) {
            fv9 fv9Var = new fv9((byte) 5);
            zabVar.v = str2;
            zabVar.y = 2;
            if (jn4.E(eo3Var, fv9Var, zabVar) == jc3Var) {
                return jc3Var;
            }
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, la3 la3Var) {
        abb abbVar;
        if (la3Var instanceof abb) {
            abbVar = (abb) la3Var;
            int i = abbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                abbVar.x = i - Integer.MIN_VALUE;
            } else {
                abbVar = new abb(this, la3Var);
            }
        } else {
            abbVar = new abb(this, la3Var);
        }
        Object obj = abbVar.v;
        int i2 = abbVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 19);
            abbVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, abbVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
