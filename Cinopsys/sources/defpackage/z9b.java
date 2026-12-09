package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class z9b implements id7 {
    public static final z9b a = new z9b();
    public static final id7 b = rn3.C(ocg.a);
    public static final id7 c = rn3.C(y47.a);
    public static final id7 d = rn3.C(d15.Companion.serializer());
    public static final k9e e = zsk.h("PaywallEvent.Data", new i9e[0], new wva((byte) 10));

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        hqb hqbVar;
        String str;
        String str2;
        String str3;
        String str4;
        Integer numValueOf;
        String str5;
        String str6;
        String str7;
        if (!(jv3Var instanceof tmb)) {
            throw new o9e("PaywallEvent.Data only supports JSON deserialization");
        }
        tmb tmbVar = (tmb) jv3Var;
        pb7 pb7VarG = xa7.g(tmbVar.m());
        String str8 = null;
        if (pb7VarG.containsKey("presentedOfferingContext")) {
            ha7 ha7VarD = tmbVar.d();
            iqb iqbVar = iqb.a;
            Object obj = pb7VarG.get("presentedOfferingContext");
            obj.getClass();
            ha7VarD.getClass();
            hqbVar = (hqb) e9e.A(ha7VarD, (wa7) obj, iqbVar, null);
        } else {
            if (!pb7VarG.containsKey("offeringIdentifier")) {
                throw new o9e("Missing offering context information");
            }
            Object obj2 = pb7VarG.get("offeringIdentifier");
            obj2.getClass();
            hqbVar = new hqb(xa7.h((wa7) obj2).d());
        }
        wa7 wa7Var = (wa7) pb7VarG.get("paywallIdentifier");
        if (wa7Var != null) {
            ha7 ha7VarD2 = tmbVar.d();
            ocg ocgVar = ocg.a;
            ha7VarD2.getClass();
            str = (String) e9e.A(ha7VarD2, wa7Var, ocgVar, null);
        } else {
            str = null;
        }
        ha7 ha7VarD3 = tmbVar.d();
        y47 y47Var = y47.a;
        Object obj3 = pb7VarG.get("paywallRevision");
        obj3.getClass();
        ha7VarD3.getClass();
        int iIntValue = ((Number) e9e.A(ha7VarD3, (wa7) obj3, y47Var, null)).intValue();
        ha7 ha7VarD4 = tmbVar.d();
        wli wliVar = wli.a;
        Object obj4 = pb7VarG.get("sessionIdentifier");
        obj4.getClass();
        ha7VarD4.getClass();
        UUID uuid = (UUID) e9e.A(ha7VarD4, (wa7) obj4, wliVar, null);
        ha7 ha7VarD5 = tmbVar.d();
        ocg ocgVar2 = ocg.a;
        Object obj5 = pb7VarG.get("displayMode");
        obj5.getClass();
        ha7VarD5.getClass();
        String str9 = (String) e9e.A(ha7VarD5, (wa7) obj5, ocgVar2, null);
        ha7 ha7VarD6 = tmbVar.d();
        Object obj6 = pb7VarG.get("localeIdentifier");
        obj6.getClass();
        ha7VarD6.getClass();
        String str10 = (String) e9e.A(ha7VarD6, (wa7) obj6, ocgVar2, null);
        ha7 ha7VarD7 = tmbVar.d();
        al1 al1Var = al1.a;
        Object obj7 = pb7VarG.get("darkMode");
        obj7.getClass();
        ha7VarD7.getClass();
        boolean zBooleanValue = ((Boolean) e9e.A(ha7VarD7, (wa7) obj7, al1Var, null)).booleanValue();
        wa7 wa7Var2 = (wa7) pb7VarG.get("exitOfferType");
        d15 d15Var = wa7Var2 != null ? (d15) tmbVar.d().a(d15.Companion.serializer(), wa7Var2) : null;
        wa7 wa7Var3 = (wa7) pb7VarG.get("exitOfferingIdentifier");
        if (wa7Var3 != null) {
            ha7 ha7VarD8 = tmbVar.d();
            ha7VarD8.getClass();
            str2 = (String) e9e.A(ha7VarD8, wa7Var3, ocgVar2, null);
        } else {
            str2 = null;
        }
        wa7 wa7Var4 = (wa7) pb7VarG.get("packageIdentifier");
        if (wa7Var4 != null) {
            ha7 ha7VarD9 = tmbVar.d();
            ha7VarD9.getClass();
            str3 = (String) e9e.A(ha7VarD9, wa7Var4, ocgVar2, null);
        } else {
            str3 = null;
        }
        wa7 wa7Var5 = (wa7) pb7VarG.get("productIdentifier");
        if (wa7Var5 != null) {
            ha7 ha7VarD10 = tmbVar.d();
            ha7VarD10.getClass();
            str4 = (String) e9e.A(ha7VarD10, wa7Var5, ocgVar2, null);
        } else {
            str4 = null;
        }
        wa7 wa7Var6 = (wa7) pb7VarG.get("errorCode");
        if (wa7Var6 != null) {
            ha7 ha7VarD11 = tmbVar.d();
            ha7VarD11.getClass();
            numValueOf = Integer.valueOf(((Number) e9e.A(ha7VarD11, wa7Var6, y47Var, null)).intValue());
        } else {
            numValueOf = null;
        }
        wa7 wa7Var7 = (wa7) pb7VarG.get("errorMessage");
        if (wa7Var7 != null) {
            ha7 ha7VarD12 = tmbVar.d();
            ha7VarD12.getClass();
            str5 = (String) e9e.A(ha7VarD12, wa7Var7, ocgVar2, null);
        } else {
            str5 = null;
        }
        wa7 wa7Var8 = (wa7) pb7VarG.get("workflowId");
        if (wa7Var8 != null) {
            ha7 ha7VarD13 = tmbVar.d();
            ha7VarD13.getClass();
            str6 = (String) e9e.A(ha7VarD13, wa7Var8, ocgVar2, null);
        } else {
            str6 = null;
        }
        wa7 wa7Var9 = (wa7) pb7VarG.get("stepId");
        if (wa7Var9 != null) {
            ha7 ha7VarD14 = tmbVar.d();
            ha7VarD14.getClass();
            str7 = (String) e9e.A(ha7VarD14, wa7Var9, ocgVar2, null);
        } else {
            str7 = null;
        }
        wa7 wa7Var10 = (wa7) pb7VarG.get("traceId");
        if (wa7Var10 != null) {
            ha7 ha7VarD15 = tmbVar.d();
            ha7VarD15.getClass();
            str8 = (String) e9e.A(ha7VarD15, wa7Var10, ocgVar2, null);
        }
        return new x9b(str, hqbVar, iIntValue, uuid, str9, str10, zBooleanValue, d15Var, str2, str3, str4, numValueOf, str5, str6, str7, str8);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        x9b x9bVar = (x9b) obj;
        x9bVar.getClass();
        k9e k9eVar = e;
        i13 i13VarC = yp4Var.c(k9eVar);
        String str = x9bVar.a;
        if (str != null) {
            i13VarC.w(k9eVar, 0, str);
        }
        i13VarC.o(k9eVar, 1, iqb.a, x9bVar.b);
        i13VarC.v(2, x9bVar.c, k9eVar);
        i13VarC.o(k9eVar, 3, wli.a, x9bVar.d);
        i13VarC.w(k9eVar, 4, x9bVar.e);
        i13VarC.w(k9eVar, 5, x9bVar.f);
        i13VarC.n(k9eVar, 6, x9bVar.g);
        d15 d15Var = x9bVar.h;
        if (d15Var != null) {
            i13VarC.o(k9eVar, 7, d15.Companion.serializer(), d15Var);
        }
        String str2 = x9bVar.i;
        if (str2 != null) {
            i13VarC.w(k9eVar, 8, str2);
        }
        String str3 = x9bVar.j;
        if (str3 != null) {
            i13VarC.w(k9eVar, 9, str3);
        }
        String str4 = x9bVar.k;
        if (str4 != null) {
            i13VarC.w(k9eVar, 10, str4);
        }
        Integer num = x9bVar.l;
        if (num != null) {
            i13VarC.v(11, num.intValue(), k9eVar);
        }
        String str5 = x9bVar.m;
        if (str5 != null) {
            i13VarC.w(k9eVar, 12, str5);
        }
        String str6 = x9bVar.n;
        if (str6 != null) {
            i13VarC.w(k9eVar, 14, str6);
        }
        String str7 = x9bVar.o;
        if (str7 != null) {
            i13VarC.w(k9eVar, 15, str7);
        }
        String str8 = x9bVar.p;
        if (str8 != null) {
            i13VarC.w(k9eVar, 16, str8);
        }
        i13VarC.a(k9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return e;
    }
}
