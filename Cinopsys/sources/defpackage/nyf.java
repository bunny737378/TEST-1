package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nyf implements bg5 {
    public final qyf a;
    public final ev3 b;
    public final id5 c;
    public final c84 d = p3.b;

    public nyf(qyf qyfVar, ev3 ev3Var, id5 id5Var) {
        this.a = qyfVar;
        this.b = ev3Var;
        this.c = id5Var;
    }

    @Override // defpackage.bg5
    public final Object a(hqd hqdVar, float f, ja3 ja3Var) {
        return c(hqdVar, f, rpe.d, (la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(hqd hqdVar, float f, gt5 gt5Var, la3 la3Var) {
        iyf iyfVar;
        gt5 gt5Var2;
        if (la3Var instanceof iyf) {
            iyfVar = (iyf) la3Var;
            int i = iyfVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                iyfVar.y = i - Integer.MIN_VALUE;
            } else {
                iyfVar = new iyf(this, la3Var);
            }
        } else {
            iyfVar = new iyf(this, la3Var);
        }
        Object objT = iyfVar.w;
        int i2 = iyfVar.y;
        if (i2 == 0) {
            d26.N(objT);
            kyf kyfVar = new kyf(this, f, gt5Var, hqdVar, null);
            iyfVar.v = gt5Var;
            iyfVar.y = 1;
            objT = i53.T(this.d, kyfVar, iyfVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
            gt5Var2 = gt5Var;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gt5Var2 = iyfVar.v;
            d26.N(objT);
        }
        y20 y20Var = (y20) objT;
        gt5Var2.j(new Float(0.0f));
        return y20Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(hqd hqdVar, float f, gt5 gt5Var, la3 la3Var) {
        lyf lyfVar;
        if (la3Var instanceof lyf) {
            lyfVar = (lyf) la3Var;
            int i = lyfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lyfVar.x = i - Integer.MIN_VALUE;
            } else {
                lyfVar = new lyf(this, la3Var);
            }
        } else {
            lyfVar = new lyf(this, la3Var);
        }
        Object objB = lyfVar.v;
        int i2 = lyfVar.x;
        if (i2 == 0) {
            d26.N(objB);
            lyfVar.x = 1;
            objB = b(hqdVar, f, gt5Var, lyfVar);
            Object obj = jc3.q;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        y20 y20Var = (y20) objB;
        return new Float(((Number) y20Var.a()).floatValue() != 0.0f ? ((Number) y20Var.b().b()).floatValue() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(hqd hqdVar, float f, float f2, jyf jyfVar, la3 la3Var) {
        myf myfVar;
        if (la3Var instanceof myf) {
            myfVar = (myf) la3Var;
            int i = myfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                myfVar.x = i - Integer.MIN_VALUE;
            } else {
                myfVar = new myf(this, la3Var);
            }
        } else {
            myfVar = new myf(this, la3Var);
        }
        myf myfVar2 = myfVar;
        Object objB = myfVar2.v;
        int i2 = myfVar2.x;
        if (i2 == 0) {
            d26.N(objB);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return leg.G(f, f2, 28);
            }
            myfVar2.x = 1;
            ev3 ev3Var = this.b;
            objB = (Math.abs(qgl.n(ev3Var, 0.0f, f2)) >= Math.abs(f) ? new ztk((Object) ev3Var, (byte) 14) : new z8a(this.c, (byte) 7)).b(hqdVar, new Float(f), new Float(f2), jyfVar, myfVar2);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        return ((y20) objB).c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nyf)) {
            return false;
        }
        nyf nyfVar = (nyf) obj;
        return e77.i(nyfVar.c, this.c) && e77.i(nyfVar.b, this.b) && e77.i(nyfVar.a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + (this.c.hashCode() * 31)) * 31);
    }
}
