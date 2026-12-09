package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p30 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;

    public /* synthetic */ p30(float f, float f2, float f3, byte b) {
        this.q = b;
        this.t = f;
        this.u = f2;
        this.v = f3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        int i = 4;
        float f = 0.4f;
        int i2 = 2;
        int i3 = 0;
        float f2 = this.t;
        float f3 = this.v;
        float f4 = this.u;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                god godVar = (god) obj;
                godVar.getClass();
                godVar.f(f2, (1.2f * f3) + f4, 4.3f * f3, f3 * 5.6f);
                return woiVar;
            case 1:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float f5 = this.u;
                float f6 = f5 * 4.3f;
                float f7 = this.t;
                float f8 = this.v;
                float f9 = f8 + 0.4f;
                godVar2.e(f7 - f6, f9);
                godVar2.a(f7, b3.e(godVar2, f7, f8 - 1.6f, f7 + f6, f9, f5, 1.2f, f8), f6, 0.0f, -180.0f);
                godVar2.m();
                return woiVar;
            case 2:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float f10 = this.u;
                float f11 = 3.2f * f10;
                float f12 = this.t;
                float f13 = f12 - f11;
                float f14 = this.v;
                float f15 = (4.2f * f10) + f14;
                godVar3.e(f13, f15);
                godVar3.h(f12, b3.e(godVar3, f12, (7.0f * f10) + f14, f12 + f11, f15, f10, 5.4f, f14), f13, f15);
                godVar3.m();
                return woiVar;
            case 3:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                ew ewVarA = hw.a();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
                float f16 = this.t;
                ew.a(ewVarA, qgl.f(f16, jFloatToRawIntBits));
                ai2 ai2VarE0 = ph4Var.E0();
                long jO = ai2VarE0.O();
                ai2VarE0.H().j();
                try {
                    ((p26) ai2VarE0.t).g(ewVarA, 0);
                    ph4.H0(ph4Var, wl2.c(0.65f, -72057594037927936L), 0L, 0L, 0.0f, null, 0, 126);
                    lra.v(ai2VarE0, jO);
                    ph4.X0(ph4Var, wl2.c(0.9f, -4294967296L), f16, (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), 0.0f, new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 104);
                    return woiVar;
                } catch (Throwable th) {
                    lra.v(ai2VarE0, jO);
                    throw th;
                }
            case 4:
                god godVar4 = (god) obj;
                godVar4.getClass();
                float f17 = f4 * 0.75f;
                godVar4.e(f2 - f17, (f4 * 0.3f) + f3);
                godVar4.h((0.1f * f4) + f2, f17 + f3, (0.85f * f4) + f2, f3 - (f4 * 0.15f));
                return woiVar;
            case 5:
                god godVar5 = (god) obj;
                godVar5.getClass();
                float f18 = f4 * 0.6f;
                float f19 = (0.55f * f4) + f3;
                godVar5.e(f2 - f18, f19);
                godVar5.h(f2, (0.05f * f4) + f3, f18 + f2, f19);
                return woiVar;
            case 6:
                god godVar6 = (god) obj;
                godVar6.getClass();
                float f20 = f4 * 0.8f;
                godVar6.e(f2 - f20, f3);
                float f21 = f4 * 0.4f;
                float f22 = (0.75f * f4) + f3;
                godVar6.h(f2 - f21, f22, f2, (f4 * 0.05f) + f3);
                godVar6.h(f21 + f2, f22, f2 + f20, f3);
                return woiVar;
            case 7:
                god godVar7 = (god) obj;
                godVar7.getClass();
                float f23 = this.u;
                float f24 = 0.7f * f23;
                float f25 = this.t;
                float f26 = f25 - f24;
                float f27 = this.v;
                godVar7.e(f26, f27);
                godVar7.h(f25, b3.e(godVar7, f25, (0.12f * f23) + f27, f25 + f24, f27, f23, 0.95f, f27), f26, f27);
                godVar7.m();
                return woiVar;
            case 8:
                god godVar8 = (god) obj;
                godVar8.getClass();
                float f28 = f4 * 0.95f;
                float f29 = (f4 * 0.25f) + f3;
                godVar8.e(f2 - f28, f29);
                godVar8.h(f2, f3 - f28, f28 + f2, f29);
                return woiVar;
            case 9:
                god godVar9 = (god) obj;
                godVar9.getClass();
                float f30 = f4 - (1.3f * f3);
                float f31 = this.t;
                godVar9.e(f31, f30);
                float f32 = f3 * 0.2f;
                float f33 = f4 - (f3 * 0.5f);
                float f34 = f3 * 0.95f;
                float f35 = (f3 * 0.1f) + f4;
                godVar9.b(f31 + f32, f33, f31 + f34, f35, f31, f4 + f34);
                godVar9.b(f31 - f34, f35, f31 - f32, f33, f31, f30);
                godVar9.m();
                return woiVar;
            case 10:
                god godVar10 = (god) obj;
                godVar10.getClass();
                float f36 = f2 - f4;
                float f37 = f3 - f4;
                godVar10.e(f36, f37);
                float f38 = f2 + f4;
                godVar10.d(f38, f37);
                float f39 = f3 + f4;
                godVar10.d(f36, f39);
                godVar10.d(f38, f39);
                return woiVar;
            case 11:
                god godVar11 = (god) obj;
                godVar11.getClass();
                float f40 = f4 * 0.8f;
                float f41 = (f4 * 0.3f) + f3;
                godVar11.e(f2 - f40, f41);
                godVar11.h(f2, f3 - (f4 * 0.9f), f40 + f2, f41);
                return woiVar;
            case 12:
                god godVar12 = (god) obj;
                godVar12.getClass();
                float f42 = 0.45f * f4;
                float f43 = (f4 * 0.2f) + f3;
                godVar12.e(f2 - f42, f43);
                godVar12.h(f2, (f4 * 0.5f) + f3, f42 + f2, f43);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                god godVar13 = (god) obj;
                godVar13.getClass();
                float f44 = f2 - 6.5f;
                float f45 = f4 + 4.0f;
                godVar13.e(f44, f45);
                godVar13.b(f44, f4 - (f3 * 0.4f), f2 - 1.3000001f, f4 - (0.6f * f3), 1.95f + f2, f4 - f3);
                float f46 = f2 + 6.5f;
                godVar13.b(2.6000001f + f2, f4 - (0.55f * f3), f46, f4 - (f3 * 0.35f), f46, f45);
                godVar13.m();
                return woiVar;
            case 14:
                god godVar14 = (god) obj;
                godVar14.getClass();
                float f47 = f4 * 0.95f;
                float f48 = (f4 * 0.3f) + f3;
                godVar14.e(f2 - f47, f48);
                godVar14.h(f2, f3 - (f4 * 1.05f), f47 + f2, f48);
                return woiVar;
            case 15:
                god godVar15 = (god) obj;
                godVar15.getClass();
                float f49 = (f3 * 16.0f) + 6.0f;
                godVar15.f(f2, f4 - 4.0f, f49, f49);
                return woiVar;
            case 16:
                god godVar16 = (god) obj;
                godVar16.getClass();
                while (i3 < 8) {
                    float fZ = ez1.Z((i3 * 45.0f) + 22.0f);
                    float fZ2 = ez1.Z(8.0f);
                    double d = fZ - fZ2;
                    float f50 = f4 - 4.0f;
                    godVar16.e((((float) Math.cos(d)) * 9.0f) + f2, (((float) Math.sin(d)) * 9.0f) + f50);
                    double d2 = fZ;
                    float f51 = (6.0f * f3) + 14.0f;
                    godVar16.d((((float) Math.cos(d2)) * f51) + f2, (((float) Math.sin(d2)) * f51) + f50);
                    double d3 = fZ + fZ2;
                    godVar16.d((((float) Math.cos(d3)) * 9.0f) + f2, (((float) Math.sin(d3)) * 9.0f) + f50);
                    godVar16.m();
                    i3++;
                }
                return woiVar;
            case 17:
                god godVar17 = (god) obj;
                godVar17.getClass();
                godVar17.e(50.0f, f2);
                float f52 = f2 - 1.4f;
                float f53 = 2.4f + f2;
                godVar17.h(54.5f, f52, 58.5f, f4 + f53);
                float f54 = 3.8f + f2;
                godVar17.h(54.5f, f54, 50.0f, 2.6f + f2);
                godVar17.h(45.5f, f54, 41.5f, f53 + f3);
                godVar17.h(45.5f, f52, 50.0f, f2);
                godVar17.m();
                return woiVar;
            case 18:
                god godVar18 = (god) obj;
                godVar18.getClass();
                float f55 = f4 - 3.0f;
                godVar18.e(f2 - 1.3f, f55);
                godVar18.d((f2 - 0.8f) - (f3 * 0.2f), f55 - f3);
                godVar18.d(f2 + 1.3f, f55);
                godVar18.m();
                return woiVar;
            case 19:
                god godVar19 = (god) obj;
                godVar19.getClass();
                int[] iArr = {-1, 1};
                int i4 = 0;
                while (i4 < i2) {
                    int i5 = iArr[i4];
                    int i6 = 0;
                    while (i6 < i) {
                        float f56 = i6;
                        float fU = k2g.U(f2, 0.25f * f56, 8) * 0.5f;
                        float f57 = i5;
                        float f58 = f56 - 1.5f;
                        godVar19.e((f57 * 1.4f) + f4, (f58 * 0.9f) + f3 + f);
                        godVar19.h((3.4f * f57) + f4, (f58 * 1.2f) + (f3 - 1.4f) + fU, (f57 * 4.4f) + f4, (f58 * 1.6f) + f3 + 1.2f + fU);
                        i6++;
                        f = f;
                        i = 4;
                    }
                    i4++;
                    i2 = 2;
                    i = 4;
                }
                return woiVar;
            case 20:
                god godVar20 = (god) obj;
                godVar20.getClass();
                godVar20.f(f2, f4, (k2g.z(f3) * 19.0f) + 2.0f, (k2g.z(f3) * 19.0f) + 2.0f);
                return woiVar;
            case 21:
                god godVar21 = (god) obj;
                godVar21.getClass();
                while (i3 < 8) {
                    float fE0 = hz1.E0((i3 * 45.0f) + 12.0f);
                    float f59 = (10.0f * f2) + 4.0f;
                    float fC = lra.c(1.0f, f2, 5.0f, f59);
                    double d4 = fE0;
                    godVar21.e((((float) Math.cos(d4)) * f59) + f4, (((float) Math.sin(d4)) * f59) + f3);
                    godVar21.d((((float) Math.cos(d4)) * fC) + f4, (((float) Math.sin(d4)) * fC) + f3);
                    i3++;
                }
                return woiVar;
            case 22:
                god godVar22 = (god) obj;
                godVar22.getClass();
                godVar22.i(new float[]{50.0f, 12.0f, 74.0f, 19.0f, 82.0f, 41.0f, 86.0f + f2, 63.0f, 85.0f + f4, 79.0f, 80.0f + f3, 92.0f, 70.0f, 89.0f, 30.0f, 89.0f, 20.0f - f3, 92.0f, 15.0f - f4, 79.0f, 14.0f - f2, 63.0f, 18.0f, 41.0f, 26.0f, 19.0f}, true, 0.9f);
                return woiVar;
            case 23:
                god godVar23 = (god) obj;
                godVar23.getClass();
                float f60 = (f4 - 1.5f) - f3;
                godVar23.f(f2 - 1.5f, f60, 1.7f, 1.0f);
                godVar23.f(f2 + 1.5f, f60, 1.7f, 1.0f);
                return woiVar;
            case 24:
                god godVar24 = (god) obj;
                godVar24.getClass();
                godVar24.e(72.0f, 82.0f);
                godVar24.h(84.0f, (f2 * 2.0f) + 76.0f, 97.0f, (f4 * 3.0f) + 70.0f);
                godVar24.e(18.0f, 86.0f);
                godVar24.h(12.0f, (f3 * 2.0f) + 94.0f, 10.0f, 100.0f);
                return woiVar;
            case 25:
                god godVar25 = (god) obj;
                godVar25.getClass();
                godVar25.a(this.t, this.u, 13.0f, (k2g.C(f3, 3, 4) * 180.0f) - 20.0f, 40.0f);
                return woiVar;
            case 26:
                god godVar26 = (god) obj;
                godVar26.getClass();
                godVar26.f((f2 - 2.6f) + f4, 44.2f, 2.5f * f3, 1.9f * f3);
                godVar26.f(f2 + 3.0f + f4, 47.9f, 1.1f * f3, f3 * 0.9f);
                return woiVar;
            case 27:
                god godVar27 = (god) obj;
                godVar27.getClass();
                godVar27.f(f2 + f4, 57.0f, 5.148f * f3, 6.6f * f3);
                return woiVar;
            case 28:
                god godVar28 = (god) obj;
                godVar28.getClass();
                float f61 = f2 + f4;
                float f62 = this.v;
                float f63 = 3.96f * f62;
                float f64 = f61 - f63;
                float f65 = (2.9699998f * f62) + 57.0f;
                godVar28.e(f64, f65);
                godVar28.h(f61, b3.e(godVar28, f61, (7.92f * f62) + 57.0f, f61 + f63, f65, 5.28f, f62, 57.0f), f64, f65);
                godVar28.m();
                return woiVar;
            default:
                god godVar29 = (god) obj;
                godVar29.getClass();
                float[] fArr = {38.5f, 61.5f};
                while (i3 < 2) {
                    float f66 = f3 * 0.9f;
                    godVar29.f(fArr[i3] + f2, f4 - f66, 1.3f, Math.min(1.35f, f66));
                    i3++;
                }
                return woiVar;
        }
    }
}
