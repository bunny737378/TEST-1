package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ryi implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ ryi() {
        this.q = (byte) 29;
        zvj zvjVar = zvj.a;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 1:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7.v0(mn7Var, 4, null, wpa.w0, 6);
                return woiVar;
            case 2:
                snh snhVar = (snh) obj;
                snhVar.getClass();
                return snhVar.a;
            case 3:
                ((String) obj).getClass();
                return woiVar;
            case 4:
                return Long.valueOf(((zy0) obj).a);
            case 5:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                return cg5.m((String) k3bVar.q, "=", as4.K((String) k3bVar.t));
            case 6:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.e("rating", "append", false);
                return woiVar;
            case 7:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.e("rating,seasons,episodes", "append", false);
                return woiVar;
            case 8:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.e("episode_level_1", "extended", false);
                return woiVar;
            case 9:
                kad kadVar4 = (kad) obj;
                kadVar4.e(cg5.h(kadVar4, 1, "page", false, 100), "limit", false);
                return woiVar;
            case 10:
                kad kadVar5 = (kad) obj;
                kadVar5.getClass();
                kadVar5.e(20, "limit", false);
                return woiVar;
            case 11:
                kad kadVar6 = (kad) obj;
                kadVar6.getClass();
                kadVar6.e(1, "limit", false);
                return woiVar;
            case 12:
                ol8 ol8Var = (ol8) obj;
                ol8Var.getClass();
                return "[" + ((ml8) ol8Var.a()).get(2) + "](" + ((ml8) ol8Var.a()).get(1) + ")";
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ol8 ol8Var2 = (ol8) obj;
                ol8Var2.getClass();
                z1d z1dVar = hdj.a;
                return hdj.b("**", (String) ((ml8) ol8Var2.a()).get(2));
            case 14:
                ol8 ol8Var3 = (ol8) obj;
                ol8Var3.getClass();
                z1d z1dVar2 = hdj.a;
                return hdj.b("*", (String) ((ml8) ol8Var3.a()).get(2));
            case 15:
                ol8 ol8Var4 = (ol8) obj;
                ol8Var4.getClass();
                z1d z1dVar3 = hdj.a;
                return hdj.b("~~", (String) ((ml8) ol8Var4.a()).get(2));
            case 16:
                ol8 ol8Var5 = (ol8) obj;
                ol8Var5.getClass();
                return bjb.m(((ml8) ol8Var5.a()).get(1), "`", "`");
            case 17:
                ol8 ol8Var6 = (ol8) obj;
                ol8Var6.getClass();
                return lra.p("\n", ql2.R0(xcg.c1(xcg.y1((String) ((ml8) ol8Var6.a()).get(1)).toString()), "\n", null, null, new ryi((byte) 18), 30), "\n\n");
            case 18:
                String str = (String) obj;
                str.getClass();
                return "> ".concat(str);
            case 19:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 20:
                plj pljVar = (plj) obj;
                pljVar.getClass();
                return new iji(pljVar.b(), pljVar.n(), pljVar.d());
            case 21:
                kad kadVar7 = (kad) obj;
                kadVar7.getClass();
                kadVar7.e("preview", "extended", false);
                return woiVar;
            case 22:
                cze czeVar = (cze) obj;
                czeVar.getClass();
                return czeVar.y();
            case 23:
                cze czeVar2 = (cze) obj;
                czeVar2.getClass();
                return czeVar2.g();
            case 24:
                n0a n0aVar = (n0a) obj;
                n0aVar.getClass();
                return n0aVar.f;
            case 25:
                n0a n0aVar2 = (n0a) obj;
                n0aVar2.getClass();
                return n0aVar2.b;
            case 26:
                String str2 = (String) obj;
                if (str2 != null) {
                    return bn1.N(xcg.f1(str2, "https://"));
                }
                return null;
            case 27:
                ((vtg) obj).getClass();
                return "planning";
            case 28:
                ((vtg) obj).getClass();
                return "planning";
            default:
                zvj zvjVar = zvj.a;
                List list = (List) obj;
                list.getClass();
                return zvj.p(new ryi((byte) 27), list);
        }
    }

    public /* synthetic */ ryi(byte b) {
        this.q = b;
    }
}
