package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class yh3 {
    public final egi a;
    public final w4h b;
    public final j27 c;
    public final hc3 d;
    public p4g e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final CursorAnchorInfo.Builder j = new CursorAnchorInfo.Builder();
    public final float[] k = vl8.a();
    public final Matrix l = new Matrix();

    public yh3(egi egiVar, w4h w4hVar, j27 j27Var, hc3 hc3Var) {
        this.a = egiVar;
        this.b = w4hVar;
        this.c = j27Var;
        this.d = hc3Var;
    }

    public final CursorAnchorInfo a() {
        dh7 dh7Var;
        dh7 dh7VarC;
        u4h u4hVarD;
        int iG;
        int iF;
        w4h w4hVar = this.b;
        dh7 dh7VarF = w4hVar.f();
        if (dh7VarF != null) {
            if (!dh7VarF.w()) {
                dh7VarF = null;
            }
            if (dh7VarF != null && (dh7Var = (dh7) w4hVar.d.getValue()) != null) {
                if (!dh7Var.w()) {
                    dh7Var = null;
                }
                if (dh7Var != null && (dh7VarC = w4hVar.c()) != null) {
                    if (!dh7VarC.w()) {
                        dh7VarC = null;
                    }
                    if (dh7VarC != null && (u4hVarD = w4hVar.d()) != null) {
                        r0h r0hVarF = this.a.f();
                        float[] fArr = this.k;
                        vl8.e(fArr);
                        dh7VarF.r(fArr);
                        Matrix matrix = this.l;
                        jn4.d0(matrix, fArr);
                        b1d b1dVarM = q6e.W(dh7Var).m(dh7VarF.S(dh7Var, 0L));
                        b1d b1dVarM2 = q6e.W(dh7VarC).m(dh7VarF.S(dh7VarC, 0L));
                        long j = r0hVarF.v;
                        h5h h5hVar = r0hVarF.w;
                        boolean z = this.f;
                        boolean z2 = this.g;
                        boolean z3 = this.h;
                        boolean z4 = this.i;
                        CursorAnchorInfo.Builder builder = this.j;
                        builder.reset();
                        builder.setMatrix(matrix);
                        int iG2 = h5h.g(j);
                        builder.setSelectionRange(iG2, h5h.f(j));
                        xad xadVar = xad.t;
                        if (z && iG2 >= 0) {
                            b1d b1dVarC = u4hVarD.c(iG2);
                            float fT = zsk.t(b1dVarC.a, 0.0f, (int) (u4hVarD.c >> 32));
                            boolean zD0 = xg7.d0(b1dVarM, fT, b1dVarC.b);
                            boolean zD1 = xg7.d0(b1dVarM, fT, b1dVarC.d);
                            boolean z5 = u4hVarD.a(iG2) == xadVar;
                            int i = (zD0 || zD1) ? 1 : 0;
                            if (!zD0 || !zD1) {
                                i |= 2;
                            }
                            if (z5) {
                                i |= 4;
                            }
                            int i2 = i;
                            float f = b1dVarC.b;
                            float f2 = b1dVarC.d;
                            builder.setInsertionMarkerLocation(fT, f, f2, f2, i2);
                        }
                        if (z2) {
                            if (h5hVar != null) {
                                long j2 = h5hVar.a;
                                iG = h5h.g(j2);
                                iF = h5h.f(j2);
                            } else {
                                iG = -1;
                                iF = -1;
                            }
                            if (iG >= 0 && iG < iF) {
                                builder.setComposingText(iG, r0hVarF.u.subSequence(iG, iF));
                                float[] fArr2 = new float[(iF - iG) << 2];
                                u4hVarD.b.a(ual.c(iG, iF), fArr2);
                                int i3 = iG;
                                while (i3 < iF) {
                                    int i4 = (i3 - iG) << 2;
                                    float f3 = fArr2[i4];
                                    float f4 = fArr2[i4 + 1];
                                    float f5 = fArr2[i4 + 2];
                                    float f6 = fArr2[i4 + 3];
                                    int i5 = iG;
                                    int i6 = (b1dVarM.a < f5 ? 1 : 0) & (f3 < b1dVarM.c ? 1 : 0) & (b1dVarM.b < f6 ? 1 : 0) & (f4 < b1dVarM.d ? 1 : 0);
                                    if (!xg7.d0(b1dVarM, f3, f4) || !xg7.d0(b1dVarM, f5, f6)) {
                                        i6 |= 2;
                                    }
                                    if (u4hVarD.a(i3) == xadVar) {
                                        i6 |= 4;
                                    }
                                    builder.addCharacterBounds(i3, f3, f4, f5, f6, i6);
                                    i3++;
                                    iG = i5;
                                }
                            }
                        }
                        int i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 33 && z3) {
                            x4.j(builder, b1dVarM2);
                        }
                        if (i7 >= 34 && z4) {
                            o4.b(builder, u4hVarD, b1dVarM);
                        }
                        return builder.build();
                    }
                }
            }
        }
        return null;
    }
}
