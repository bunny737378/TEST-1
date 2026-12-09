package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ss implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;

    public /* synthetic */ ss(xld xldVar, int i) {
        this.q = (byte) 27;
        this.t = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        switch (b) {
            case 0:
                return Boolean.valueOf(((lk5) obj).A1(i));
            case 1:
                return Boolean.valueOf(((lk5) obj).A1(i));
            case 2:
                god godVar = (god) obj;
                godVar.getClass();
                s47 s47VarY = zsk.Y(zsk.b0(i, 28), 2);
                int i2 = s47VarY.q;
                int i3 = s47VarY.t;
                int i4 = s47VarY.u;
                if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
                    while (true) {
                        float f = ((((i2 * 360.0f) / 28.0f) + ((i2 * 7) % 5)) * 3.1415927f) / 180.0f;
                        float f2 = ((i2 * 11) % 9) + 36.0f;
                        float f3 = (((i2 % 3) * 0.7f) + 1.6f) / 60.0f;
                        double d = f;
                        godVar.e((((float) Math.cos(d)) * f2) + 50.0f, (f2 * ((float) Math.sin(d))) + 48.0f);
                        double d2 = f - f3;
                        godVar.d((((float) Math.cos(d2)) * 75.0f) + 50.0f, (((float) Math.sin(d2)) * 75.0f) + 48.0f);
                        double d3 = f + f3;
                        godVar.d((((float) Math.cos(d3)) * 75.0f) + 50.0f, (((float) Math.sin(d3)) * 75.0f) + 48.0f);
                        godVar.m();
                        if (i2 != i3) {
                            i2 += i4;
                        }
                    }
                }
                return woiVar;
            case 3:
                god godVar2 = (god) obj;
                godVar2.getClass();
                float f4 = i;
                godVar2.e((13.5f * f4) + 50.0f, 40.4f);
                godVar2.d((f4 * 14.5f) + 50.0f, 47.8f);
                return woiVar;
            case 4:
                god godVar3 = (god) obj;
                godVar3.getClass();
                float f5 = i;
                hz1.u0(godVar3, new float[]{(25.5f * f5) + 50.0f, 39.0f, (20.0f * f5) + 50.0f, 39.0f, (18.5f * f5) + 50.0f, 55.0f, (10.0f * f5) + 50.0f, 62.0f, (9.5f * f5) + 50.0f, 66.0f, (17.0f * f5) + 50.0f, 66.5f, (23.0f * f5) + 50.0f, 60.0f, (f5 * 26.0f) + 50.0f, 49.0f}, 2.0f);
                return woiVar;
            case 5:
                god godVar4 = (god) obj;
                godVar4.getClass();
                float f6 = i;
                float f7 = (3.5f * f6) + 50.0f;
                godVar4.e(f7, 52.5f);
                godVar4.h(b3.e(godVar4, b3.e(godVar4, b3.e(godVar4, (2.6f * f6) + 50.0f, 42.5f, (6.0f * f6) + 50.0f, 39.5f, f6, 13.0f, 50.0f), 35.5f, (19.5f * f6) + 50.0f, 39.0f, f6, 21.5f, 50.0f), 46.5f, (16.0f * f6) + 50.0f, 49.5f, f6, 9.0f, 50.0f), 53.0f, f7, 52.5f);
                godVar4.m();
                return woiVar;
            case 6:
                god godVar5 = (god) obj;
                godVar5.getClass();
                float f8 = i;
                godVar5.e((21.0f * f8) + 50.0f, 45.0f);
                godVar5.d(b3.e(godVar5, (28.0f * f8) + 50.0f, 40.0f, (30.5f * f8) + 50.0f, 31.5f, f8, 36.5f, 50.0f), 37.0f);
                godVar5.h((29.0f * f8) + 50.0f, 44.0f, (f8 * 23.0f) + 50.0f, 52.0f);
                godVar5.m();
                return woiVar;
            case 7:
                god godVar6 = (god) obj;
                godVar6.getClass();
                godVar6.f((i * 33.5f) + 50.0f, 34.2f, 4.8f, 2.8f);
                return woiVar;
            case 8:
                god godVar7 = (god) obj;
                godVar7.getClass();
                godVar7.f((i * 33.5f) + 50.0f, 34.2f, 3.0f, 1.5f);
                return woiVar;
            case 9:
                god godVar8 = (god) obj;
                godVar8.getClass();
                godVar8.e(sy1.G(i, 6.0f), 82.0f);
                godVar8.d(sy1.G(i, 26.0f), 88.0f);
                godVar8.h(sy1.G(i, 31.0f), 75.0f, sy1.G(i, 34.0f), 61.0f);
                godVar8.d(sy1.G(i, 23.0f), 65.0f);
                godVar8.h(sy1.G(i, 17.0f), 74.0f, sy1.G(i, 6.0f), 82.0f);
                godVar8.m();
                return woiVar;
            case 10:
                god godVar9 = (god) obj;
                godVar9.getClass();
                float f9 = i;
                godVar9.e((18.0f * f9) + 50.0f, 44.0f);
                godVar9.h(b3.e(godVar9, (f9 * 34.0f) + 50.0f, 38.5f, (48.5f * f9) + 50.0f, 43.5f, f9, 37.0f, 50.0f), 52.5f, (f9 * 19.0f) + 50.0f, 57.0f);
                godVar9.m();
                return woiVar;
            case 11:
                god godVar10 = (god) obj;
                godVar10.getClass();
                float f10 = i;
                float f11 = (23.0f * f10) + 50.0f;
                godVar10.e(f11, 46.6f);
                godVar10.h(b3.e(godVar10, (34.0f * f10) + 50.0f, 42.5f, (43.0f * f10) + 50.0f, 44.4f, f10, 35.0f, 50.0f), 49.8f, f11, 52.6f);
                godVar10.m();
                return woiVar;
            case 12:
                god godVar11 = (god) obj;
                godVar11.getClass();
                for (int i5 = -1; i5 < 2; i5++) {
                    float f12 = i;
                    float f13 = i5;
                    godVar11.e((11.0f * f12) + 50.0f, (2.0f * f13) + 58.0f);
                    godVar11.h((20.0f * f12) + 50.0f, (3.4f * f13) + 56.0f, (f12 * 29.0f) + 50.0f, (f13 * 5.2f) + 55.0f);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                god godVar12 = (god) obj;
                godVar12.getClass();
                float[] fArr = i == 0 ? new float[]{14.0f, 30.0f, 86.0f, 64.0f, 70.0f, 12.0f} : new float[]{84.0f, 26.0f, 18.0f, 70.0f, 32.0f, 12.0f};
                for (int i6 = 0; i6 < 3; i6++) {
                    int i7 = i6 << 1;
                    float f14 = fArr[i7];
                    float f15 = fArr[i7 + 1];
                    float fD = lra.D(i6, 0.3f, 1.6f, 1.8f);
                    float f16 = f15 - fD;
                    godVar12.e(f14, f16);
                    godVar12.h(f14, f15, f14 + fD, f15);
                    godVar12.h(f14, f15, f14, f15 + fD);
                    godVar12.h(f14, f15, f14 - fD, f15);
                    godVar12.h(f14, f15, f14, f16);
                    godVar12.m();
                }
                return woiVar;
            case 14:
                ((Integer) obj).getClass();
                return Integer.valueOf(i);
            case 15:
                hx4 hx4Var = (hx4) obj;
                return hx4.a(hx4Var, null, 0, hx4Var.g.e(Integer.valueOf(i)), null, null, null, null, 32703);
            case 16:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            case 17:
                return Boolean.valueOf(((lk5) obj).A1(i));
            case 18:
                return Boolean.valueOf(((lk5) obj).A1(i));
            case 19:
                return Boolean.valueOf(((lk5) obj).t1(i));
            case 20:
                int iIntValue = ((Integer) obj).intValue();
                ja4.q.getClass();
                ja4 ja4Var = ja4.t;
                ja4 ja4Var2 = ja4.v;
                if (i == 3) {
                    int i8 = iIntValue % 10;
                    if (i8 != 0) {
                        if (i8 == 4) {
                            return ja4.u;
                        }
                        if (i8 != 9) {
                            return ja4Var;
                        }
                    }
                } else if (iIntValue % (((i * 3) - Math.min(i, 3)) + 1) != 0) {
                    return ja4Var;
                }
                return ja4Var2;
            case 21:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            case 22:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            case 23:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            case 24:
                kad kadVar = (kad) obj;
                kadVar.e(cg5.h(kadVar, 50, "limit", false, i), "offset", false);
                kadVar.e("poster", "append_to_response", false);
                return woiVar;
            case 25:
                kad kadVar2 = (kad) obj;
                kadVar2.e(cg5.h(kadVar2, 50, "limit", false, i), "offset", false);
                kadVar2.e("poster", "append_to_response", false);
                return woiVar;
            case 26:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            case 27:
                omd omdVar = (omd) obj;
                omdVar.getClass();
                return omd.a(omdVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, xld.h(omdVar.p, Integer.valueOf(i)), null, null, null, null, 1015807);
            case 28:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
            default:
                ((fl7) obj).getClass();
                return new x56(v76.e(i));
        }
    }

    public /* synthetic */ ss(int i, byte b) {
        this.q = b;
        this.t = i;
    }
}
