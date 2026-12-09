package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class li7 implements xa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa9 b;
    public final /* synthetic */ pi7 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ xa9 e;

    public /* synthetic */ li7(xa9 xa9Var, pi7 pi7Var, int i, xa9 xa9Var2, byte b) {
        this.a = b;
        this.c = pi7Var;
        this.d = i;
        this.e = xa9Var2;
        this.b = xa9Var;
    }

    @Override // defpackage.xa9
    public final int a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.a();
    }

    @Override // defpackage.xa9
    public final int b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.b();
    }

    @Override // defpackage.xa9
    public final Map c() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.c();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[LOOP:0: B:11:0x002f->B:32:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[SYNTHETIC] */
    @Override // defpackage.xa9
    public final void d() {
        byte b = this.a;
        xa9 xa9Var = this.e;
        int i = this.d;
        pi7 pi7Var = this.c;
        switch (b) {
            case 0:
                pi7Var.w = i;
                xa9Var.d();
                h4a h4aVar = pi7Var.E;
                y3a y3aVar = pi7Var.D;
                long[] jArr = y3aVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            int i5 = 0;
                            while (i5 < i4) {
                                if ((255 & j) < 128) {
                                    int i6 = (i2 << 3) + i5;
                                    Object obj = y3aVar.b[i6];
                                    vdg vdgVar = (vdg) y3aVar.c[i6];
                                    int iK = h4aVar.k(obj);
                                    if (iK >= 0) {
                                        if (iK >= pi7Var.w) {
                                            Object obj2 = v7h.d;
                                            Object[] objArr = h4aVar.q;
                                            Object obj3 = objArr[iK];
                                            objArr[iK] = obj2;
                                        } else {
                                            i3 = i3;
                                        }
                                    }
                                    if (pi7Var.B.b(obj)) {
                                        vdgVar.a();
                                    }
                                    y3aVar.l(i6);
                                } else {
                                    i3 = i3;
                                }
                                j >>= i3;
                                i5++;
                                i3 = i3;
                            }
                            if (i4 == i3) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                pi7Var.f(pi7Var.v);
                break;
            default:
                pi7Var.v = i;
                xa9Var.d();
                if (pi7Var.q.A == null) {
                    pi7Var.f(pi7Var.v);
                }
                break;
        }
    }

    @Override // defpackage.xa9
    public final gt5 e() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.e();
    }

    @Override // defpackage.xa9
    public final ut5 f() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.f();
    }

    @Override // defpackage.xa9
    public final gt5 g() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.g();
    }
}
