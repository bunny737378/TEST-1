package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zk6 {
    public int a;
    public float b;
    public final Object c;

    public zk6(s4h s4hVar) {
        this.c = s4hVar;
        this.a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        s4h s4hVar = (s4h) this.c;
        int i2 = 1;
        if (z) {
            int iD = k2a.D(s4hVar.f, i, z);
            int lineStart = s4hVar.f.getLineStart(iD);
            int iE = s4hVar.e(iD);
            if (i == lineStart || i == iE) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i << 2;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fH = z3 ? s4hVar.h(i, z) : s4hVar.i(i, z);
        if (z2) {
            this.a = i4;
            this.b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(float f, la3 la3Var) {
        o2d o2dVar;
        if (la3Var instanceof o2d) {
            o2dVar = (o2d) la3Var;
            int i = o2dVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                o2dVar.x = i - Integer.MIN_VALUE;
            } else {
                o2dVar = new o2d(this, la3Var);
            }
        } else {
            o2dVar = new o2d(this, la3Var);
        }
        Object objP = o2dVar.v;
        int i2 = o2dVar.x;
        if (i2 == 0) {
            d26.N(objP);
            o03 o03Var = (o03) this.c;
            Float f2 = new Float(f);
            o2dVar.x = 1;
            objP = o03Var.p(f2, o2dVar);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objP);
        }
        this.b += ((Number) objP).floatValue();
        return woi.a;
    }

    public zk6(int i, o03 o03Var) {
        this.a = i;
        this.c = o03Var;
    }
}
