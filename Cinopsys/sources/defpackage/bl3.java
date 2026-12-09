package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class bl3 {
    public final wv0 a;
    public final jk3 b;
    public final ne4 c;
    public final bsh d;

    public bl3(wv0 wv0Var, jk3 jk3Var, ne4 ne4Var, bsh bshVar) {
        wv0Var.getClass();
        jk3Var.getClass();
        ne4Var.getClass();
        bshVar.getClass();
        this.a = wv0Var;
        this.b = jk3Var;
        this.c = ne4Var;
        this.d = bshVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(wh9 wh9Var, int i, String str, la3 la3Var) {
        tk3 tk3Var;
        wh9 wh9Var2;
        int i2;
        String str2;
        if (la3Var instanceof tk3) {
            tk3Var = (tk3) la3Var;
            int i3 = tk3Var.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tk3Var.A = i3 - Integer.MIN_VALUE;
            } else {
                tk3Var = new tk3(this, la3Var);
            }
        } else {
            tk3Var = new tk3(this, la3Var);
        }
        Object obj = tk3Var.y;
        int i4 = tk3Var.A;
        woi woiVar = woi.a;
        if (i4 == 0) {
            d26.N(obj);
            String strX = ul8.x(this.a, str);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            tk3Var.v = wh9Var;
            tk3Var.w = strX;
            tk3Var.x = i;
            tk3Var.A = 1;
            qk3 qk3Var = (qk3) this.b;
            Object objL0 = leg.L0(tk3Var, new kk3((byte) 0, i, jA, null, qk3Var, wh9Var, strX), qk3Var.a);
            jc3 jc3Var = jc3.q;
            if (objL0 != jc3Var) {
                objL0 = woiVar;
            }
            if (objL0 == jc3Var) {
                return jc3Var;
            }
            wh9Var2 = wh9Var;
            i2 = i;
            str2 = strX;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = tk3Var.x;
            str2 = tk3Var.w;
            wh9Var2 = tk3Var.v;
            d26.N(obj);
        }
        ne4 ne4Var = this.c;
        ui3 ui3Var = (ui3) ne4Var.getValue();
        ui3Var.getClass();
        wh9Var2.getClass();
        str2.getClass();
        ri3 ri3Var = ri3.a;
        String strA = ri3.a(i2, wh9Var2, str2);
        mzf mzfVar = ui3Var.b;
        mi3 mi3Var = (mi3) mzfVar.get(strA);
        if (mi3Var == null) {
            mi3Var = new mi3(null, null);
        }
        mi3 mi3VarA = mi3.a(mi3Var, 1);
        if (mi3VarA.a == null && mi3VarA.b == null) {
            mzfVar.remove(strA);
        } else {
            mzfVar.put(strA, mi3VarA);
        }
        ui3 ui3Var2 = (ui3) ne4Var.getValue();
        ui3Var2.getClass();
        String strA2 = ri3.a(i2, wh9Var2, "");
        mzf mzfVar2 = ui3Var2.b;
        mi3 mi3Var2 = (mi3) mzfVar2.get(strA2);
        if (mi3Var2 == null) {
            mi3Var2 = new mi3(null, null);
        }
        mi3 mi3VarA2 = mi3.a(mi3Var2, 1);
        if (mi3VarA2.a == null && mi3VarA2.b == null) {
            mzfVar2.remove(strA2);
        } else {
            mzfVar2.put(strA2, mi3VarA2);
        }
        f();
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(wh9 wh9Var, int i, String str, la3 la3Var) {
        uk3 uk3Var;
        wh9 wh9Var2;
        int i2;
        String str2;
        if (la3Var instanceof uk3) {
            uk3Var = (uk3) la3Var;
            int i3 = uk3Var.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uk3Var.A = i3 - Integer.MIN_VALUE;
            } else {
                uk3Var = new uk3(this, la3Var);
            }
        } else {
            uk3Var = new uk3(this, la3Var);
        }
        Object obj = uk3Var.y;
        int i4 = uk3Var.A;
        woi woiVar = woi.a;
        if (i4 == 0) {
            d26.N(obj);
            String strX = ul8.x(this.a, str);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            uk3Var.v = wh9Var;
            uk3Var.w = strX;
            uk3Var.x = i;
            uk3Var.A = 1;
            qk3 qk3Var = (qk3) this.b;
            Object objL0 = leg.L0(uk3Var, new kk3((byte) 1, i, jA, null, qk3Var, wh9Var, strX), qk3Var.a);
            jc3 jc3Var = jc3.q;
            if (objL0 != jc3Var) {
                objL0 = woiVar;
            }
            if (objL0 == jc3Var) {
                return jc3Var;
            }
            wh9Var2 = wh9Var;
            i2 = i;
            str2 = strX;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = uk3Var.x;
            str2 = uk3Var.w;
            wh9Var2 = uk3Var.v;
            d26.N(obj);
        }
        ui3 ui3Var = (ui3) this.c.getValue();
        ui3Var.getClass();
        wh9Var2.getClass();
        str2.getClass();
        ri3 ri3Var = ri3.a;
        String strA = ri3.a(i2, wh9Var2, str2);
        mzf mzfVar = ui3Var.b;
        mi3 mi3Var = (mi3) mzfVar.get(strA);
        if (mi3Var == null) {
            mi3Var = new mi3(null, null);
        }
        mi3 mi3VarA = mi3.a(mi3Var, 1);
        if (mi3VarA.a == null && mi3VarA.b == null) {
            mzfVar.remove(strA);
        } else {
            mzfVar.put(strA, mi3VarA);
        }
        f();
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(wh9 wh9Var, int i, String str, la3 la3Var) {
        vk3 vk3Var;
        wh9 wh9Var2;
        int i2;
        String str2;
        if (la3Var instanceof vk3) {
            vk3Var = (vk3) la3Var;
            int i3 = vk3Var.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vk3Var.A = i3 - Integer.MIN_VALUE;
            } else {
                vk3Var = new vk3(this, la3Var);
            }
        } else {
            vk3Var = new vk3(this, la3Var);
        }
        Object obj = vk3Var.y;
        int i4 = vk3Var.A;
        woi woiVar = woi.a;
        if (i4 == 0) {
            d26.N(obj);
            String strX = ul8.x(this.a, str);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            vk3Var.v = wh9Var;
            vk3Var.w = strX;
            vk3Var.x = i;
            vk3Var.A = 1;
            qk3 qk3Var = (qk3) this.b;
            Object objL0 = leg.L0(vk3Var, new kk3((byte) 2, i, jA, null, qk3Var, wh9Var, strX), qk3Var.a);
            jc3 jc3Var = jc3.q;
            if (objL0 != jc3Var) {
                objL0 = woiVar;
            }
            if (objL0 == jc3Var) {
                return jc3Var;
            }
            wh9Var2 = wh9Var;
            i2 = i;
            str2 = strX;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = vk3Var.x;
            str2 = vk3Var.w;
            wh9Var2 = vk3Var.v;
            d26.N(obj);
        }
        ne4 ne4Var = this.c;
        ui3 ui3Var = (ui3) ne4Var.getValue();
        ui3Var.getClass();
        wh9Var2.getClass();
        str2.getClass();
        ri3 ri3Var = ri3.a;
        String strA = ri3.a(i2, wh9Var2, str2);
        mzf mzfVar = ui3Var.b;
        mi3 mi3Var = (mi3) mzfVar.get(strA);
        if (mi3Var == null) {
            mi3Var = new mi3(null, null);
        }
        mi3 mi3VarA = mi3.a(mi3Var, 2);
        if (mi3VarA.a == null && mi3VarA.b == null) {
            mzfVar.remove(strA);
        } else {
            mzfVar.put(strA, mi3VarA);
        }
        ui3 ui3Var2 = (ui3) ne4Var.getValue();
        ui3Var2.getClass();
        String strA2 = ri3.a(i2, wh9Var2, "");
        mzf mzfVar2 = ui3Var2.b;
        mi3 mi3Var2 = (mi3) mzfVar2.get(strA2);
        if (mi3Var2 == null) {
            mi3Var2 = new mi3(null, null);
        }
        mi3 mi3VarA2 = mi3.a(mi3Var2, 2);
        if (mi3VarA2.a == null && mi3VarA2.b == null) {
            mzfVar2.remove(strA2);
        } else {
            mzfVar2.put(strA2, mi3VarA2);
        }
        f();
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(wh9 wh9Var, int i, String str, la3 la3Var) {
        wk3 wk3Var;
        wh9 wh9Var2;
        int i2;
        String str2;
        if (la3Var instanceof wk3) {
            wk3Var = (wk3) la3Var;
            int i3 = wk3Var.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wk3Var.A = i3 - Integer.MIN_VALUE;
            } else {
                wk3Var = new wk3(this, la3Var);
            }
        } else {
            wk3Var = new wk3(this, la3Var);
        }
        Object obj = wk3Var.y;
        int i4 = wk3Var.A;
        woi woiVar = woi.a;
        if (i4 == 0) {
            d26.N(obj);
            String strX = ul8.x(this.a, str);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            wk3Var.v = wh9Var;
            wk3Var.w = strX;
            wk3Var.x = i;
            wk3Var.A = 1;
            qk3 qk3Var = (qk3) this.b;
            Object objL0 = leg.L0(wk3Var, new kk3((byte) 3, i, jA, null, qk3Var, wh9Var, strX), qk3Var.a);
            jc3 jc3Var = jc3.q;
            if (objL0 != jc3Var) {
                objL0 = woiVar;
            }
            if (objL0 == jc3Var) {
                return jc3Var;
            }
            wh9Var2 = wh9Var;
            i2 = i;
            str2 = strX;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = wk3Var.x;
            str2 = wk3Var.w;
            wh9Var2 = wk3Var.v;
            d26.N(obj);
        }
        ui3 ui3Var = (ui3) this.c.getValue();
        ui3Var.getClass();
        wh9Var2.getClass();
        str2.getClass();
        ri3 ri3Var = ri3.a;
        String strA = ri3.a(i2, wh9Var2, str2);
        mzf mzfVar = ui3Var.b;
        mi3 mi3Var = (mi3) mzfVar.get(strA);
        if (mi3Var == null) {
            mi3Var = new mi3(null, null);
        }
        mi3 mi3VarA = mi3.a(mi3Var, 2);
        if (mi3VarA.a == null && mi3VarA.b == null) {
            mzfVar.remove(strA);
        } else {
            mzfVar.put(strA, mi3VarA);
        }
        f();
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(wh9 wh9Var, int i, String str, la3 la3Var) {
        xk3 xk3Var;
        String strX;
        wh9 wh9Var2;
        int i2;
        if (la3Var instanceof xk3) {
            xk3Var = (xk3) la3Var;
            int i3 = xk3Var.A;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                xk3Var.A = i3 - Integer.MIN_VALUE;
            } else {
                xk3Var = new xk3(this, la3Var);
            }
        } else {
            xk3Var = new xk3(this, la3Var);
        }
        Object obj = xk3Var.y;
        int i4 = xk3Var.A;
        woi woiVar = woi.a;
        if (i4 == 0) {
            d26.N(obj);
            strX = ul8.x(this.a, str);
            xk3Var.v = wh9Var;
            xk3Var.w = strX;
            xk3Var.x = i;
            xk3Var.A = 1;
            qk3 qk3Var = (qk3) this.b;
            Object objM0 = leg.M0(xk3Var, new lk3(qk3Var, wh9Var, i, strX, null, (byte) 2), qk3Var.a, false, true);
            jc3 jc3Var = jc3.q;
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 == jc3Var) {
                return jc3Var;
            }
            wh9Var2 = wh9Var;
            i2 = i;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = xk3Var.x;
            String str2 = xk3Var.w;
            wh9 wh9Var3 = xk3Var.v;
            d26.N(obj);
            strX = str2;
            wh9Var2 = wh9Var3;
        }
        ui3 ui3Var = (ui3) this.c.getValue();
        ui3Var.getClass();
        wh9Var2.getClass();
        strX.getClass();
        ri3 ri3Var = ri3.a;
        String strA = ri3.a(i2, wh9Var2, strX);
        mzf mzfVar = ui3Var.b;
        mzfVar.remove(strA);
        f();
        return woiVar;
    }

    public final void f() {
        this.d.a(grh.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ArrayList arrayList, la3 la3Var) {
        yk3 yk3Var;
        if (la3Var instanceof yk3) {
            yk3Var = (yk3) la3Var;
            int i = yk3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yk3Var.x = i - Integer.MIN_VALUE;
            } else {
                yk3Var = new yk3(this, la3Var);
            }
        } else {
            yk3Var = new yk3(this, la3Var);
        }
        Object obj = yk3Var.v;
        int i2 = yk3Var.x;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        if (i2 == 0) {
            d26.N(obj);
            if (arrayList.isEmpty()) {
                return woiVar;
            }
            yk3Var.x = 1;
            qk3 qk3Var = (qk3) this.b;
            Object objL0 = leg.L0(yk3Var, new c8((byte) 7, ja3Var, qk3Var, arrayList), qk3Var.a);
            jc3 jc3Var = jc3.q;
            if (objL0 != jc3Var) {
                objL0 = woiVar;
            }
            if (objL0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        f();
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object h(wh9 wh9Var, int i, String str, String str2, la3 la3Var) {
        zk3 zk3Var;
        wh9 wh9Var2;
        int i2;
        String str3;
        String str4;
        if (la3Var instanceof zk3) {
            zk3Var = (zk3) la3Var;
            int i3 = zk3Var.B;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zk3Var.B = i3 - Integer.MIN_VALUE;
            } else {
                zk3Var = new zk3(this, la3Var);
            }
        } else {
            zk3Var = new zk3(this, la3Var);
        }
        Object objL0 = zk3Var.z;
        int i4 = zk3Var.B;
        if (i4 == 0) {
            d26.N(objL0);
            String strX = ul8.x(this.a, str);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            zk3Var.v = wh9Var;
            zk3Var.w = str2;
            zk3Var.x = strX;
            zk3Var.y = i;
            zk3Var.B = 1;
            qk3 qk3Var = (qk3) this.b;
            objL0 = leg.L0(zk3Var, new mk3((byte) 0, i, jA, null, qk3Var, wh9Var, strX, str2), qk3Var.a);
            jc3 jc3Var = jc3.q;
            if (objL0 == jc3Var) {
                return jc3Var;
            }
            wh9Var2 = wh9Var;
            i2 = i;
            str3 = str2;
            str4 = strX;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = zk3Var.y;
            str4 = zk3Var.x;
            str3 = zk3Var.w;
            wh9Var2 = zk3Var.v;
            d26.N(objL0);
        }
        ((ui3) this.c.getValue()).a(wh9Var2, i2, str4, new sk3((rk3) objL0, str3, (byte) 0));
        f();
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object i(wh9 wh9Var, int i, String str, String str2, la3 la3Var) {
        al3 al3Var;
        wh9 wh9Var2;
        int i2;
        String str3;
        String str4;
        if (la3Var instanceof al3) {
            al3Var = (al3) la3Var;
            int i3 = al3Var.B;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                al3Var.B = i3 - Integer.MIN_VALUE;
            } else {
                al3Var = new al3(this, la3Var);
            }
        } else {
            al3Var = new al3(this, la3Var);
        }
        Object objL0 = al3Var.z;
        int i4 = al3Var.B;
        if (i4 == 0) {
            d26.N(objL0);
            String strX = ul8.x(this.a, str);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            al3Var.v = wh9Var;
            al3Var.w = str2;
            al3Var.x = strX;
            al3Var.y = i;
            al3Var.B = 1;
            qk3 qk3Var = (qk3) this.b;
            objL0 = leg.L0(al3Var, new mk3((byte) 1, i, jA, null, qk3Var, wh9Var, strX, str2), qk3Var.a);
            jc3 jc3Var = jc3.q;
            if (objL0 == jc3Var) {
                return jc3Var;
            }
            wh9Var2 = wh9Var;
            i2 = i;
            str3 = str2;
            str4 = strX;
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = al3Var.y;
            str4 = al3Var.x;
            str3 = al3Var.w;
            wh9Var2 = al3Var.v;
            d26.N(objL0);
        }
        ((ui3) this.c.getValue()).a(wh9Var2, i2, str4, new sk3((rk3) objL0, str3, (byte) 1));
        f();
        return woi.a;
    }
}
