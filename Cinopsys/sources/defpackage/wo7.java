package defpackage;

import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wo7 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ wo7(long j, float[] fArr, m1d m1dVar, l1d l1dVar) {
        this.q = (byte) 1;
        this.t = j;
        this.u = fArr;
        this.v = m1dVar;
        this.w = l1dVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        float[] fArr;
        int i;
        int i2;
        s4h s4hVar;
        boolean z;
        boolean z2;
        float fA;
        float fA2;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.w;
        long j = this.t;
        Object obj3 = this.v;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                ((kib) obj).v(new ek0((ArrayList) obj3, j, (om7) obj2));
                ((vo7) obj4).a.s.getValue();
                break;
            case 1:
                float[] fArr2 = (float[]) obj4;
                m1d m1dVar = (m1d) obj3;
                l1d l1dVar = (l1d) obj2;
                o3b o3bVar = (o3b) obj;
                int i3 = o3bVar.b;
                zv zvVar = o3bVar.a;
                int iF = o3bVar.c;
                int iG = i3 > h5h.g(j) ? o3bVar.b : h5h.g(j);
                if (iF >= h5h.f(j)) {
                    iF = h5h.f(j);
                }
                long jC = ual.c(o3bVar.c(iG), o3bVar.c(iF));
                int i4 = m1dVar.q;
                s4h s4hVar2 = zvVar.d;
                int iG2 = h5h.g(jC);
                int iF2 = h5h.f(jC);
                Layout layout = s4hVar2.f;
                int length = layout.getText().length();
                if (iG2 < 0) {
                    k17.a("startOffset must be > 0");
                }
                if (iG2 >= length) {
                    k17.a("startOffset must be less than text length");
                }
                if (iF2 <= iG2) {
                    k17.a("endOffset must be greater than startOffset");
                }
                if (iF2 > length) {
                    k17.a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i4 < ((iF2 - iG2) << 2)) {
                    k17.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int iF3 = s4hVar2.f(iG2);
                int iF4 = s4hVar2.f(iF2 - 1);
                zk6 zk6Var = new zk6(s4hVar2);
                if (iF3 <= iF4) {
                    int i5 = i4;
                    while (true) {
                        int lineStart = layout.getLineStart(iF3);
                        fArr = fArr2;
                        int iE = s4hVar2.e(iF3);
                        int iMax = Math.max(iG2, lineStart);
                        int iMin = Math.min(iF2, iE);
                        float fG = s4hVar2.g(iF3);
                        float fD = s4hVar2.d(iF3);
                        i = i4;
                        boolean z3 = layout.getParagraphDirection(iF3) == 1;
                        int i6 = iMax;
                        while (i6 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i6);
                            int i7 = iMin;
                            boolean z4 = z3;
                            if (!z3) {
                                s4hVar = s4hVar2;
                                z = false;
                                z2 = true;
                                if (zIsRtlCharAt) {
                                    fA = zk6Var.a(i6, false, false, true);
                                    fA2 = zk6Var.a(i6 + 1, true, true, true);
                                } else {
                                    fA2 = zk6Var.a(i6, z, z, z);
                                    fA = zk6Var.a(i6 + 1, z2, z2, z);
                                }
                            } else if (zIsRtlCharAt) {
                                z2 = true;
                                if (zIsRtlCharAt) {
                                    float fA3 = zk6Var.a(i6, false, false, false);
                                    s4hVar = s4hVar2;
                                    fA2 = zk6Var.a(i6 + 1, true, true, false);
                                    fA = fA3;
                                } else {
                                    s4hVar = s4hVar2;
                                    z = false;
                                    fA2 = zk6Var.a(i6, z, z, z);
                                    fA = zk6Var.a(i6 + 1, z2, z2, z);
                                }
                            } else {
                                fA2 = zk6Var.a(i6, false, false, true);
                                s4hVar = s4hVar2;
                                fA = zk6Var.a(i6 + 1, true, true, true);
                            }
                            fArr[i5] = fA2;
                            fArr[i5 + 1] = fG;
                            fArr[i5 + 2] = fA;
                            fArr[i5 + 3] = fD;
                            i5 += 4;
                            i6++;
                            z3 = z4;
                            s4hVar2 = s4hVar;
                            iMin = i7;
                        }
                        s4h s4hVar3 = s4hVar2;
                        i2 = 0;
                        if (iF3 != iF4) {
                            iF3++;
                            i4 = i;
                            fArr2 = fArr;
                            s4hVar2 = s4hVar3;
                        }
                    }
                } else {
                    fArr = fArr2;
                    i = i4;
                    i2 = 0;
                }
                if (zvVar.g) {
                    int iE2 = h5h.e(jC);
                    for (int i8 = i2; i8 < iE2; i8++) {
                        int i9 = i + (i8 << 2);
                        fArr[i9 + 1] = 0.0f;
                        fArr[i9 + 3] = zvVar.f;
                    }
                }
                int iE3 = m1dVar.q + (h5h.e(jC) << 2);
                for (int i10 = m1dVar.q; i10 < iE3; i10 += 4) {
                    int i11 = i10 + 1;
                    float f = fArr[i11];
                    float f2 = l1dVar.q;
                    fArr[i11] = f + f2;
                    int i12 = i10 + 3;
                    fArr[i12] = fArr[i12] + f2;
                }
                m1dVar.q = iE3;
                l1dVar.q += zvVar.f;
                break;
            default:
                duf dufVar = (duf) obj4;
                lib libVar = (lib) obj3;
                ab9 ab9Var = (ab9) obj2;
                kib kibVar = (kib) obj;
                znd zndVar = (znd) dufVar.G.getValue();
                if (zndVar == null) {
                    kibVar.g(libVar, 0, 0, 0.0f);
                } else {
                    u73 u73Var = zndVar.a;
                    long j2 = dufVar.J;
                    long jB = (((int) (j2 >> 32)) == 0 || ((int) (j2 & 4294967295L)) == 0) ? 4575657222473777152L : u73Var.b(d26.P(j2), d26.P(j));
                    long jR = (((long) ul8.R(Float.intBitsToFloat((int) (jB >> 32)) * ((int) (dufVar.J >> 32)))) << 32) | (((long) ul8.R(Float.intBitsToFloat((int) (jB & 4294967295L)) * ((int) (dufVar.J & 4294967295L)))) & 4294967295L);
                    long jRound = (((long) Math.round(((ab9Var.getLayoutDirection() == eh7.q ? 0.0f : (-1.0f) * 0.0f) + 1.0f) * ((((int) (j >> 32)) - ((int) (jR >> 32))) / 2.0f))) << 32) | (((long) Math.round((1.0f + 0.0f) * ((((int) (j & 4294967295L)) - ((int) (jR & 4294967295L))) / 2.0f))) & 4294967295L);
                    kib.s(kibVar, libVar, (int) (jRound >> 32), (int) (jRound & 4294967295L), new xa(jB, (byte) 22), 4);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ wo7(Object obj, Object obj2, long j, ab9 ab9Var, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = j;
        this.w = ab9Var;
    }
}
