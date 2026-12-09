package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ta1 implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ ta1(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x025d  */
    /* JADX WARN: Code duplicated, block: B:49:0x025f  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((l8e) obj).getClass();
                return woiVar;
            case 1:
                s71 s71Var = (s71) obj;
                s71Var.getClass();
                int i = ob1.a[s71Var.ordinal()];
                if (i == 1) {
                    return "overlay";
                }
                if (i == 2) {
                    return "edge_to_edge";
                }
                if (i == 3) {
                    return "nested";
                }
                qp3.c();
                return null;
            case 2:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.d(l8eVar);
                return woiVar;
            case 3:
            case 4:
                return woiVar;
            case 5:
                ((ujc) obj).getClass();
                return woiVar;
            case 6:
                ((ujc) obj).getClass();
                return woiVar;
            case 7:
                ((ujc) obj).getClass();
                return woiVar;
            case 8:
                zb6 zb6Var = (zb6) obj;
                zb6Var.getClass();
                return zb6Var.a;
            case 9:
                mj1 mj1Var = (mj1) obj;
                mj1Var.getClass();
                return mj1Var.a;
            case 10:
                s96 s96Var = (s96) obj;
                s96Var.getClass();
                return dr4.r(s96Var);
            case 11:
                z76 z76Var = (z76) obj;
                z76Var.getClass();
                z76Var.a(-72057594037927936L);
                z76Var.b(20.0f);
                z76Var.c(0.0f);
                sh3 sh3Var = nl4.b;
                sh3Var.getClass();
                z76Var.h = new s96(sh3Var, 0L, 2139095040L);
                return woiVar;
            case 12:
                ((Long) obj).getClass();
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                j8e.r((l8e) obj, 0);
                return woiVar;
            case 14:
                double dDoubleValue = ((Double) obj).doubleValue();
                if (0.0d > dDoubleValue || dDoubleValue > 1.0d) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                return Double.valueOf(((Double) obj).doubleValue() - 0.05d);
            case 16:
                if (((Double) obj).doubleValue() >= 0.0d) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 17:
                double dDoubleValue2 = ((Double) obj).doubleValue();
                if (0.0d > dDoubleValue2 || dDoubleValue2 > 1.0d) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 18:
                god godVar = (god) obj;
                b3.C(godVar, 40.0f, 76.0f, 50.0f, 91.0f);
                godVar.d(60.0f, 76.0f);
                godVar.d(63.0f, 78.0f);
                b3.u(godVar, 50.0f, 98.0f, 37.0f, 78.0f);
                return woiVar;
            case 19:
                god godVar2 = (god) obj;
                b3.C(godVar2, 36.0f, 77.0f, 40.0f, 76.0f);
                b3.u(godVar2, 54.0f, 99.0f, 50.0f, 103.0f);
                godVar2.e(60.0f, 76.0f);
                godVar2.d(64.0f, 78.0f);
                b3.u(godVar2, 42.0f, 104.0f, 35.0f, 104.0f);
                return woiVar;
            case 20:
                god godVar3 = (god) obj;
                godVar3.getClass();
                for (int i2 = 0; i2 < 10; i2++) {
                    float f = ((i2 * 23) % 52) + 24.0f;
                    float f2 = (((i2 * 7) % 4) * 4.5f) + 83.0f;
                    if (Math.abs(f - 50.0f) > 12.0f) {
                        godVar3.f(f, f2, 0.9f, 0.9f);
                    }
                }
                return woiVar;
            case 21:
                god godVar4 = (god) obj;
                godVar4.getClass();
                godVar4.e(30.0f, 64.0f);
                godVar4.h(40.0f, 79.0f, 50.0f, 80.0f);
                godVar4.h(60.0f, 79.0f, 70.0f, 64.0f);
                return woiVar;
            case 22:
                god godVar5 = (god) obj;
                godVar5.getClass();
                godVar5.e(24.0f, 56.0f);
                godVar5.b(19.0f, 38.0f, 26.0f, 22.0f, 50.0f, 21.0f);
                godVar5.b(74.0f, 22.0f, 81.0f, 38.0f, 76.0f, 56.0f);
                godVar5.d(73.5f, 55.0f);
                godVar5.h(73.0f, 42.0f, 66.0f, 37.0f);
                godVar5.h(58.0f, 33.0f, 50.0f, 38.0f);
                godVar5.h(42.0f, 33.0f, 34.0f, 37.0f);
                godVar5.h(27.0f, 42.0f, 26.5f, 55.0f);
                godVar5.m();
                return woiVar;
            case 23:
                god godVar6 = (god) obj;
                godVar6.getClass();
                godVar6.e(31.0f, 32.0f);
                godVar6.h(42.0f, 24.0f, 58.0f, 25.0f);
                return woiVar;
            case 24:
                god godVar7 = (god) obj;
                godVar7.getClass();
                godVar7.e(31.0f, 81.0f);
                godVar7.b(31.0f, 71.0f, 35.0f, 65.0f, 41.0f, 63.0f);
                b3.u(godVar7, 46.0f, 75.0f, 50.0f, 88.0f);
                godVar7.e(69.0f, 81.0f);
                godVar7.b(69.0f, 71.0f, 65.0f, 65.0f, 59.0f, 63.0f);
                b3.u(godVar7, 54.0f, 75.0f, 50.0f, 88.0f);
                return woiVar;
            case 25:
                god godVar8 = (god) obj;
                godVar8.getClass();
                godVar8.e(31.0f, 81.0f);
                godVar8.b(31.0f, 71.0f, 35.0f, 65.0f, 41.0f, 63.0f);
                godVar8.e(69.0f, 81.0f);
                godVar8.b(69.0f, 71.0f, 65.0f, 65.0f, 59.0f, 63.0f);
                godVar8.e(50.0f, 88.0f);
                godVar8.d(50.0f, 104.0f);
                godVar8.e(20.0f, 100.0f);
                godVar8.d(30.0f, 88.0f);
                godVar8.e(80.0f, 100.0f);
                godVar8.d(70.0f, 88.0f);
                return woiVar;
            case 26:
                god godVar9 = (god) obj;
                godVar9.getClass();
                godVar9.e(36.0f, 23.0f);
                godVar9.b(27.0f, 25.0f, 22.0f, 36.0f, 23.5f, 49.0f);
                godVar9.d(27.0f, 49.0f);
                godVar9.h(28.0f, 36.0f, 36.0f, 30.0f);
                godVar9.m();
                return woiVar;
            case 27:
                god godVar10 = (god) obj;
                b3.C(godVar10, 26.5f, 35.0f, 31.0f, 29.0f);
                godVar10.e(25.5f, 40.0f);
                godVar10.d(30.0f, 34.0f);
                return woiVar;
            case 28:
                god godVar11 = (god) obj;
                godVar11.getClass();
                godVar11.e(40.0f, 19.0f);
                godVar11.h(54.0f, 9.0f, 72.0f, 9.0f);
                godVar11.e(80.0f, 34.0f);
                godVar11.h(83.0f, 44.0f, 82.0f, 54.0f);
                return woiVar;
            default:
                god godVar12 = (god) obj;
                godVar12.getClass();
                godVar12.e(23.0f, 46.0f);
                godVar12.h(50.0f, 41.0f, 77.0f, 46.0f);
                godVar12.d(76.0f, 58.0f);
                godVar12.h(63.0f, 62.0f, 50.0f, 56.5f);
                godVar12.h(37.0f, 62.0f, 24.0f, 58.0f);
                godVar12.m();
                return woiVar;
        }
    }
}
