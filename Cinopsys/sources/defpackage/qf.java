package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;

    public /* synthetic */ qf(et5 et5Var, byte b) {
        this.q = b;
        this.t = et5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        boolean z = false;
        woi woiVar = woi.a;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 1:
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                xcdVar2.c(zsk.t(fFloatValue, 0.0f, 1.0f));
                xcdVar2.o(fFloatValue);
                xcdVar2.p(fFloatValue);
                return woiVar;
            case 2:
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                xcdVar3.c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 3:
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                xcdVar4.c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 4:
                xcd xcdVar5 = (xcd) obj;
                xcdVar5.getClass();
                float fN = dg.n(((Number) et5Var.b()).floatValue(), 0.31f, 0.1f);
                xcdVar5.c((1.0f - dg.n(((Number) et5Var.b()).floatValue(), 0.7f, 0.04f)) * fN);
                xcdVar5.D(xcdVar5.K.b() * 12.0f * (1.0f - nl4.d.b(fN)));
                return woiVar;
            case 5:
                xcd xcdVar6 = (xcd) obj;
                xcdVar6.getClass();
                xcdVar6.o(((Number) et5Var.b()).floatValue());
                xcdVar6.p(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 6:
                ((xcd) obj).c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 7:
                et5Var.b();
                return woiVar;
            case 8:
                ((Boolean) obj).booleanValue();
                et5Var.b();
                return woiVar;
            case 9:
                xcd xcdVar7 = (xcd) obj;
                xcdVar7.getClass();
                float fJ = r01.j(((Number) et5Var.b()).floatValue());
                float fW = tl8.w(1.0f, 0.78f, fJ);
                xcdVar7.o(fW);
                xcdVar7.p(fW);
                xcdVar7.w(Float.intBitsToFloat((int) (xcdVar7.I >> 32)) * (-fJ) * 0.7f);
                xcdVar7.c(1.0f - fJ);
                return woiVar;
            case 10:
                xcd xcdVar8 = (xcd) obj;
                xcdVar8.getClass();
                float fJ2 = r01.j(((Number) et5Var.b()).floatValue());
                float fW2 = tl8.w(0.78f, 1.0f, fJ2);
                xcdVar8.o(fW2);
                xcdVar8.p(fW2);
                xcdVar8.w(Float.intBitsToFloat((int) (xcdVar8.I >> 32)) * (1.0f - fJ2) * 0.7f);
                xcdVar8.c(fJ2);
                return woiVar;
            case 11:
                xcd xcdVar9 = (xcd) obj;
                xcdVar9.getClass();
                float fK = r01.k(((Number) et5Var.b()).floatValue());
                float fMin = Math.min(ee6.b(fK, 0.45f, 0.1f, 0.0f, 1.0f), ee6.b(0.95f, fK, 0.1f, 0.0f, 1.0f));
                xcdVar9.c(fMin);
                float fB = (nl4.g.b(fMin) * 0.1f) + 0.9f;
                xcdVar9.o(fB);
                xcdVar9.p(fB);
                xcdVar9.D(xcdVar9.K.b() * 8.0f * (1.0f - fMin));
                return woiVar;
            case 12:
                xcd xcdVar10 = (xcd) obj;
                xcdVar10.getClass();
                xcdVar10.c(r01.l(r01.h(((Number) et5Var.b()).floatValue())));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                xcd xcdVar11 = (xcd) obj;
                xcdVar11.getClass();
                xcdVar11.D(Float.intBitsToFloat((int) (xcdVar11.I & 4294967295L)) * (1.0f - r01.l(r01.h(((Number) et5Var.b()).floatValue()))));
                return woiVar;
            case 14:
                xcd xcdVar12 = (xcd) obj;
                xcdVar12.getClass();
                float fK2 = r01.k(((Number) et5Var.b()).floatValue());
                float fMax = 1.0f - (((float) Math.max(Math.sin(((double) r01.m(0, fK2)) * 3.141592653589793d), Math.sin(((double) r01.m(1, fK2)) * 3.141592653589793d))) * 0.1f);
                float fH = r01.h(((Number) et5Var.b()).floatValue());
                float fMin2 = fMax - (Math.min(ee6.b(fH, 0.08f, 0.04f, 0.0f, 1.0f), ee6.b(0.35000002f, fH, 0.05f, 0.0f, 1.0f)) * 0.12f);
                xcdVar12.o(fMin2);
                xcdVar12.p(fMin2);
                return woiVar;
            case 15:
                xcd xcdVar13 = (xcd) obj;
                xcdVar13.getClass();
                xcdVar13.m(((Number) et5Var.b()).floatValue() * 180.0f);
                return woiVar;
            case 16:
                xcd xcdVar14 = (xcd) obj;
                xcdVar14.getClass();
                Float f = (Float) et5Var.b();
                xcdVar14.c(f == null ? 0.0f : 1.0f);
                xcdVar14.D(f != null ? f.floatValue() : 0.0f);
                xcdVar14.s(hb1.a);
                xcdVar14.f(true);
                return woiVar;
            case 17:
                ((Boolean) obj).booleanValue();
                et5Var.b();
                return woiVar;
            case 18:
                ((Boolean) obj).booleanValue();
                et5Var.b();
                return woiVar;
            case 19:
                xcd xcdVar15 = (xcd) obj;
                xcdVar15.getClass();
                float fT = zsk.t(((Number) et5Var.b()).floatValue(), 0.0f, 1.0f);
                xcdVar15.c(fT);
                xcdVar15.D(xcdVar15.K.b() * 8.0f * (1.0f - fT));
                return woiVar;
            case 20:
                et5Var.b();
                return woiVar;
            case 21:
                xcd xcdVar16 = (xcd) obj;
                xcdVar16.getClass();
                xcdVar16.c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 22:
                xcd xcdVar17 = (xcd) obj;
                xcdVar17.getClass();
                xcdVar17.c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 23:
                xcd xcdVar18 = (xcd) obj;
                xcdVar18.getClass();
                xcdVar18.c(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 24:
                xcd xcdVar19 = (xcd) obj;
                xcdVar19.getClass();
                xcdVar19.c(zsk.t(((Number) et5Var.b()).floatValue(), 0.0f, 1.0f));
                return woiVar;
            case 25:
                xcd xcdVar20 = (xcd) obj;
                xcdVar20.getClass();
                xcdVar20.c(zsk.t(((Number) et5Var.b()).floatValue(), 0.0f, 1.0f));
                return woiVar;
            case 26:
                xcd xcdVar21 = (xcd) obj;
                xcdVar21.getClass();
                xcdVar21.o(((Number) et5Var.b()).floatValue());
                xcdVar21.p(((Number) et5Var.b()).floatValue());
                return woiVar;
            case 27:
                et5Var.b();
                return woiVar;
            case 28:
                yjg yjgVar = (yjg) obj;
                yjgVar.getClass();
                if (yjgVar == yjg.t) {
                    et5Var.b();
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                ((ujc) obj).getClass();
                et5Var.b();
                return woiVar;
        }
    }
}
