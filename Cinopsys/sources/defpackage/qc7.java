package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class qc7 {
    public final b2 a;
    public final short b;
    public int c;

    public qc7(oa7 oa7Var, b2 b2Var) {
        this.a = b2Var;
        this.b = oa7Var.i;
        this.c = ((vb7) b2Var.v).e;
    }

    public final wa7 a() {
        b2 b2Var = this.a;
        byte bY = b2Var.y();
        if (bY == 1) {
            return d(true);
        }
        if (bY == 0) {
            return d(false);
        }
        short s = this.b;
        if (bY != 6) {
            if (bY != 8) {
                b2.t(b2Var, "Cannot read Json element because of unexpected ".concat(ick.G0(bY)), 0, null, 6);
                throw null;
            }
            int i = this.c + 1;
            this.c = i;
            if (i >= s) {
                gq4.e0(s);
                throw null;
            }
            ja7 ja7VarB = b();
            this.c--;
            return ja7VarB;
        }
        int i2 = this.c;
        int i3 = i2 + 1;
        this.c = i3;
        if (i3 >= s) {
            gq4.e0(s);
            throw null;
        }
        if (i3 == 200) {
            this.c = i2;
            return (wa7) pyk.n(new ztk((Object) new oc7(this, null), (byte) 15));
        }
        byte bJ = b2Var.j((byte) 6);
        if (b2Var.y() == 4) {
            b2.t(b2Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (b2Var.d()) {
            String strN = b2Var.n();
            b2Var.j((byte) 5);
            linkedHashMap.put(strN, a());
            bJ = b2Var.h();
            if (bJ != 4) {
                if (bJ == 7) {
                    break;
                }
                b2.t(b2Var, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
        }
        if (bJ == 6) {
            b2Var.j((byte) 7);
        } else if (bJ == 4) {
            zsk.L(b2Var, "object");
            throw null;
        }
        pb7 pb7Var = new pb7(linkedHashMap);
        this.c--;
        return pb7Var;
    }

    public final ja7 b() {
        b2 b2Var = this.a;
        byte bH = b2Var.h();
        if (b2Var.y() == 4) {
            b2.t(b2Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (b2Var.d()) {
            arrayList.add(a());
            bH = b2Var.h();
            if (bH != 4) {
                boolean z = bH == 9;
                int i = b2Var.t;
                if (z) {
                    break;
                }
                b2.t(b2Var, "Expected end of the array or comma", i, null, 4);
                throw null;
            }
        }
        if (bH == 8) {
            b2Var.j((byte) 9);
        } else if (bH == 4) {
            zsk.L(b2Var, "array");
            throw null;
        }
        return new ja7(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(sv3 sv3Var, bd1 bd1Var) {
        pc7 pc7Var;
        byte bJ;
        LinkedHashMap linkedHashMap;
        qc7 qc7Var;
        byte bH;
        LinkedHashMap linkedHashMap2;
        b2 b2Var;
        if (bd1Var instanceof pc7) {
            pc7Var = (pc7) bd1Var;
            int i = pc7Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                pc7Var.B = i - Integer.MIN_VALUE;
            } else {
                pc7Var = new pc7(this, bd1Var);
            }
        } else {
            pc7Var = new pc7(this, bd1Var);
        }
        Object obj = pc7Var.z;
        int i2 = pc7Var.B;
        if (i2 != 0) {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = pc7Var.y;
            linkedHashMap2 = pc7Var.x;
            qc7Var = pc7Var.w;
            sv3 sv3Var2 = pc7Var.v;
            d26.N(obj);
            linkedHashMap2.put(str, (wa7) obj);
            bH = qc7Var.a.h();
            if (bH == 4) {
                bJ = bH;
                this = qc7Var;
                linkedHashMap = linkedHashMap2;
                sv3Var = sv3Var2;
            } else if (bH != 7) {
                b2.t(qc7Var.a, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
            b2Var = qc7Var.a;
            if (bH == 6) {
                b2Var.j((byte) 7);
            } else if (bH == 4) {
                zsk.L(b2Var, "object");
                throw null;
            }
            return new pb7(linkedHashMap2);
        }
        d26.N(obj);
        b2 b2Var2 = this.a;
        bJ = b2Var2.j((byte) 6);
        if (b2Var2.y() == 4) {
            b2.t(b2Var2, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        linkedHashMap = new LinkedHashMap();
        b2 b2Var3 = this.a;
        if (b2Var3.d()) {
            String strN = b2Var3.n();
            b2Var3.j((byte) 5);
            pc7Var.v = sv3Var;
            pc7Var.w = this;
            pc7Var.x = linkedHashMap;
            pc7Var.y = strN;
            pc7Var.B = 1;
            sv3Var.b(pc7Var);
            return jc3.q;
        }
        byte b = bJ;
        qc7Var = this;
        bH = b;
        linkedHashMap2 = linkedHashMap;
        b2Var = qc7Var.a;
        if (bH == 6) {
            b2Var.j((byte) 7);
        } else if (bH == 4) {
            zsk.L(b2Var, "object");
            throw null;
        }
        return new pb7(linkedHashMap2);
    }

    public final zb7 d(boolean z) {
        b2 b2Var = this.a;
        String strP = !z ? b2Var.p() : b2Var.n();
        return (z || !e77.i(strP, "null")) ? new jb7(strP, z, null) : mb7.INSTANCE;
    }
}
