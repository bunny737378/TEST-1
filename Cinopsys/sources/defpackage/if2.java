package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class if2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ if2(yz yzVar, int i, g63 g63Var, lib libVar, int i2) {
        this.q = (byte) 1;
        this.v = yzVar;
        this.t = i;
        this.w = g63Var;
        this.x = libVar;
        this.u = i2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        int iIntValue = this.t;
        Object obj2 = this.x;
        Object obj3 = this.w;
        Object obj4 = this.v;
        switch (b) {
            case 0:
                em1 em1Var = (em1) obj4;
                ((kd4) obj).getClass();
                nf2 nf2Var = new nf2(em1Var, (xqe) obj3, this.t, this.u, (c4b) obj2);
                if (em1Var != null) {
                    em1Var.b.add(nf2Var);
                }
                return new db1(em1Var, nf2Var, (byte) 1);
            case 1:
                kib kibVar = (kib) obj;
                kibVar.getClass();
                float fFloatValue = ((Number) ((yz) obj4).d()).floatValue() - (iIntValue / 2.0f);
                long j = ((g63) obj3).a;
                kib.m(kibVar, (lib) obj2, ul8.R(zsk.t(fFloatValue, 0.0f, g63.h(j) - iIntValue)), (g63.g(j) - i) / 2);
                return woiVar;
            case 2:
                lib libVar = (lib) obj4;
                lib libVar2 = (lib) obj3;
                lib libVar3 = (lib) obj2;
                kib kibVar2 = (kib) obj;
                kibVar2.getClass();
                kib.m(kibVar2, libVar, 0, 0);
                kib.m(kibVar2, libVar2, libVar.q + 18, (iIntValue - 12) - (libVar2.t / 2));
                kib.m(kibVar2, libVar3, i - libVar3.q, iIntValue - libVar3.f0(ym.a));
                return woiVar;
            case 3:
                ArrayList arrayList = (ArrayList) obj4;
                w5e w5eVar = (w5e) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                kib kibVar3 = (kib) obj;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    lib libVar4 = (lib) arrayList.get(i2);
                    kibVar3.g(libVar4, 0, (i - libVar4.t) / 2, 0.0f);
                }
                x5e x5eVar = x5e.a;
                int iN0 = kibVar3.N0(8.0f) + kibVar3.N0(18.0f);
                yz yzVar = w5eVar.c;
                if (yzVar != null) {
                    iIntValue = ((Number) yzVar.d()).intValue();
                }
                int i3 = iN0 + iIntValue;
                int size2 = arrayList2.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    lib libVar5 = (lib) arrayList2.get(i4);
                    kibVar3.g(libVar5, i3, (i - libVar5.t) / 2, 0.0f);
                }
                return woiVar;
            default:
                lib libVar6 = (lib) obj3;
                kib.k((kib) obj, libVar6, ((r47) ((ofk) obj4).I.p(new a57((((long) (iIntValue - libVar6.q)) << 32) | (((long) (i - libVar6.t)) & 4294967295L)), ((ab9) obj2).getLayoutDirection())).a);
                return woiVar;
        }
    }

    public /* synthetic */ if2(byte b, int i, int i2, Object obj, Object obj2, Object obj3) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.t = i;
        this.x = obj3;
        this.u = i2;
    }

    public /* synthetic */ if2(em1 em1Var, xqe xqeVar, int i, int i2, c4b c4bVar) {
        this.q = (byte) 0;
        this.v = em1Var;
        this.w = xqeVar;
        this.t = i;
        this.u = i2;
        this.x = c4bVar;
    }

    public /* synthetic */ if2(ofk ofkVar, int i, lib libVar, int i2, ab9 ab9Var) {
        this.q = (byte) 4;
        this.v = ofkVar;
        this.t = i;
        this.w = libVar;
        this.u = i2;
        this.x = ab9Var;
    }
}
