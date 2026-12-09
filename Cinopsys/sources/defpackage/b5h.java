package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b5h implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ b5h(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) throws Throwable {
        switch (this.q) {
            case 0:
                ArrayList arrayList = (ArrayList) this.t;
                ArrayList arrayList2 = (ArrayList) this.u;
                kib kibVar = (kib) obj;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        k3b k3bVar = (k3b) arrayList.get(i);
                        kib.k(kibVar, (lib) k3bVar.q, ((r47) k3bVar.t).a);
                    }
                }
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        k3b k3bVar2 = (k3b) arrayList2.get(i2);
                        lib libVar = (lib) k3bVar2.q;
                        et5 et5Var = (et5) k3bVar2.t;
                        kib.k(kibVar, libVar, et5Var != null ? ((r47) et5Var.b()).a : 0L);
                    }
                }
                return woi.a;
            case 1:
                go goVar = (go) this.t;
                aah aahVar = (aah) this.u;
                ei7 ei7Var = (ei7) obj;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(ei7Var.y0(ef4.a(oah.r(goVar))))) << 32) | (((long) Float.floatToRawIntBits(ei7Var.y0(ef4.b(oah.r(goVar))))) & 4294967295L);
                float fY0 = ei7Var.y0(48.0f) / 2.0f;
                float fJ = goVar.j();
                oy1 oy1Var = ei7Var.q;
                float fN0 = (fY0 * oy1Var.N0(fJ)) / oy1Var.N0(256.0f);
                long j = aahVar.b;
                ph4.X0(ei7Var, -72057594037927936L, fN0, jFloatToRawIntBits, 0.0f, null, 0, 56);
                ei7Var.a();
                ph4.X0(ei7Var, j, fN0, jFloatToRawIntBits, 0.0f, null, 11, 56);
                ph4.x(ei7Var, j, qt.w(oy1Var.i()), rma.h(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(((float) Math.cos(((Number) goVar.C.d()).floatValue())) * fN0)) << 32) | (((long) Float.floatToRawIntBits(((float) Math.sin(((Number) goVar.C.d()).floatValue())) * fN0)) & 4294967295L)), ei7Var.y0(2.0f), 0, null, 0.0f, 240);
                ph4.X0(ei7Var, j, ei7Var.y0(8.0f) / 2.0f, qt.w(oy1Var.i()), 0.0f, null, 0, 120);
                ph4.X0(ei7Var, aahVar.e, fN0, jFloatToRawIntBits, 0.0f, null, 4, 56);
                return woi.a;
            case 2:
                ngi ngiVar = (ngi) this.t;
                ngi ngiVar2 = (ngi) this.u;
                xcd xcdVar = (xcd) obj;
                xcdVar.o(((Number) ngiVar.B.getValue()).floatValue());
                xcdVar.p(((Number) ngiVar.B.getValue()).floatValue());
                xcdVar.c(((Number) ngiVar2.B.getValue()).floatValue());
                return woi.a;
            case 3:
                String str = (String) this.t;
                x6d x6dVar = (x6d) this.u;
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d("me", "id", false);
                kadVar.d(str, "list_id", false);
                kadVar.h = edg.v0(kadVar.a.c(x6d.Companion.serializer(), x6dVar));
                return woi.a;
            case 4:
                String str2 = (String) this.t;
                mg3 mg3Var = (mg3) this.u;
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d("me", "id", false);
                kadVar2.d(str2, "list_id", false);
                kadVar2.h = edg.v0(kadVar2.a.c(mg3.Companion.serializer(), mg3Var));
                return woi.a;
            case 5:
                return new db1((qgi) this.t, (jgi) this.u, (byte) 15);
            case 6:
                m9 m9Var = (m9) this.t;
                sbk sbkVar = (sbk) this.u;
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                int i3 = z6.c;
                sbkVar.getClass();
                f6 f6Var = sbkVar.a;
                s6 s6Var = m9Var.a;
                j8e.j(l8eVar, ql2.R0(bn1.O(f6Var.p(Integer.valueOf(z6.p(nsh.g(m9Var))), new Object[0]), f6Var.p(Integer.valueOf(z6.k(s6Var)), new Object[0]), f6Var.p(Integer.valueOf(z6.j(x71.a(s6Var, m9Var.c))), new Object[0]), z6.q(m9Var, sbkVar)), z6.o(sbkVar), null, null, null, 62));
                j8e.o(l8eVar, 0);
                return woi.a;
            case 7:
                fri friVar = (fri) this.t;
                f5 f5Var = (f5) this.u;
                ((Long) obj).getClass();
                float f = friVar.e;
                friVar.e = 0.0f;
                f5Var.j(Float.valueOf(f));
                return woi.a;
            case 8:
                ((gt5) this.t).j((gri) this.u);
                return woi.a;
            case 9:
                boolean[] zArr = (boolean[]) this.t;
                t95 t95Var = (t95) this.u;
                ((kd4) obj).getClass();
                return new db1(zArr, t95Var, (byte) 16);
            case 10:
                bch bchVar = (bch) this.t;
                e4a e4aVar = (e4a) this.u;
                cpd cpdVar = (cpd) obj;
                cpdVar.getClass();
                e4aVar.setValue(cpdVar);
                if (bchVar != null) {
                    bchVar.d(g85.w);
                }
                return woi.a;
            case 11:
                String str3 = (String) this.t;
                tyj tyjVar = (tyj) this.u;
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                nsh.n(kadVar3, str3);
                kadVar3.h = edg.v0(kadVar3.a.c(tyj.Companion.serializer(), tyjVar));
                return woi.a;
            case 12:
                String str4 = (String) this.t;
                List list = (List) this.u;
                kad kadVar4 = (kad) obj;
                kadVar4.getClass();
                kadVar4.c("Idempotency-Key", str4);
                kadVar4.h = edg.v0(kadVar4.a.c(n3k.Companion.serializer(), new n3k(list)));
                return woi.a;
            default:
                dek dekVar = (dek) this.t;
                az3 az3Var = (az3) this.u;
                synchronized (dekVar.e) {
                    if (dekVar.f == az3Var) {
                        dekVar.f = null;
                    }
                    break;
                }
                return woi.a;
        }
    }
}
