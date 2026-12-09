package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n4i implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ n4i(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        byte b2 = 1;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                zh2 zh2Var = (zh2) obj;
                zh2Var.getClass();
                syh syhVar = (syh) zh2Var.b;
                String str = syhVar.a;
                jp7 jp7Var = syhVar.b;
                if (jp7Var != null) {
                    zh2Var.a(pp6.L, new qn6(b2, ja3Var, str, jp7Var));
                    return woiVar;
                }
                ds.i("TraktHeaders needs a TokenProvider");
                return null;
            case 1:
                zh2 zh2Var2 = (zh2) obj;
                zh2Var2.getClass();
                y7i y7iVar = (y7i) zh2Var2.b;
                oqc oqcVar = y7iVar.a;
                if (oqcVar == null) {
                    ds.i("TraktRetry needs a RateLimitStateHolder");
                    return null;
                }
                ryh ryhVar = y7iVar.b;
                if (ryhVar != null) {
                    zh2Var2.a(pp6.L, new t4i(new ef8("TraktRetry"), ryhVar, oqcVar, null));
                    return woiVar;
                }
                ds.i("TraktRetry needs a TraktGlobalRateLimiter");
                return null;
            case 2:
                zh2 zh2Var3 = (zh2) obj;
                zh2Var3.getClass();
                g7i g7iVar = (g7i) zh2Var3.b;
                ryh ryhVar2 = g7iVar.a;
                if (ryhVar2 != null) {
                    zh2Var3.a(pp6.L, new r4i(ryhVar2, g7iVar.b, g7iVar.c, null));
                    return woiVar;
                }
                ds.i("TraktRateLimit needs a TraktGlobalRateLimiter");
                return null;
            case 3:
                zh2 zh2Var4 = (zh2) obj;
                zh2Var4.getClass();
                zh2Var4.a(pp6.L, new sy3(3, ja3Var, (byte) 6));
                return woiVar;
            case 4:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.c("Cache-Control", "no-cache");
                return woiVar;
            case 5:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.c("Cache-Control", "no-cache");
                kadVar2.d("me", "id", false);
                return woiVar;
            case 6:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.c("Cache-Control", "no-cache");
                kadVar3.e(1, "page", false);
                kadVar3.e(1, "limit", false);
                return woiVar;
            case 7:
                jjd jjdVar = (jjd) obj;
                jjdVar.getClass();
                return Boolean.valueOf(jjdVar.Z());
            case 8:
                o5e o5eVar = (o5e) obj;
                long j = o5eVar.x;
                pzf pzfVar = o5eVar.z;
                if (pzfVar != null) {
                    pzfVar.d(o5eVar, bki.d, o5eVar.y);
                }
                long j2 = o5eVar.x;
                if (j != j2) {
                    f5e f5eVar = o5eVar.G;
                    if (f5eVar != null) {
                        long jE = f5eVar.e();
                        long j3 = o5eVar.x;
                        if (jE > j3) {
                            o5eVar.c0();
                        } else {
                            f5eVar.k(j3);
                            if (f5eVar.a() == null) {
                                f5eVar.i(ul8.S((1.0d - ((double) f5eVar.f().a(0))) * o5eVar.x));
                            }
                        }
                    } else if (j2 != 0) {
                        o5eVar.h0();
                    }
                }
                return woiVar;
            case 9:
                jjd jjdVar2 = (jjd) obj;
                jjdVar2.getClass();
                ybe ybeVar = new ybe();
                while (jjdVar2.Z()) {
                    ybeVar.add(Integer.valueOf((int) jjdVar2.getLong(0)));
                }
                return ual.f(ybeVar);
            case 10:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                String str2 = (String) k3bVar.q;
                Object obj2 = k3bVar.t;
                if (obj2 == null) {
                    return str2;
                }
                return str2 + '=' + String.valueOf(obj2);
            case 11:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 12:
                zh2 zh2Var5 = (zh2) obj;
                zh2Var5.getClass();
                zh2Var5.a(xe8.X, new eti(((cti) zh2Var5.b).a, null));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return woiVar;
            case 14:
                return new f30(((Float) obj).floatValue());
            case 15:
                return new f30(((Integer) obj).intValue());
            case 16:
                return Integer.valueOf((int) ((f30) obj).a);
            case 17:
                return new f30(((cf4) obj).q);
            case 18:
                return new cf4(((f30) obj).a);
            case 19:
                ef4 ef4Var = (ef4) obj;
                return new g30(ef4.a(ef4Var.a), ef4.b(ef4Var.a));
            case 20:
                g30 g30Var = (g30) obj;
                return new ef4((((long) Float.floatToRawIntBits(g30Var.a)) << 32) | (((long) Float.floatToRawIntBits(g30Var.b)) & 4294967295L));
            case 21:
                ysf ysfVar = (ysf) obj;
                return new g30(Float.intBitsToFloat((int) (ysfVar.a >> 32)), Float.intBitsToFloat((int) (ysfVar.a & 4294967295L)));
            case 22:
                g30 g30Var2 = (g30) obj;
                return new ysf((((long) Float.floatToRawIntBits(g30Var2.a)) << 32) | (((long) Float.floatToRawIntBits(g30Var2.b)) & 4294967295L));
            case 23:
                rma rmaVar = (rma) obj;
                return new g30(Float.intBitsToFloat((int) (rmaVar.a >> 32)), Float.intBitsToFloat((int) (rmaVar.a & 4294967295L)));
            case 24:
                g30 g30Var3 = (g30) obj;
                return new rma((((long) Float.floatToRawIntBits(g30Var3.a)) << 32) | (((long) Float.floatToRawIntBits(g30Var3.b)) & 4294967295L));
            case 25:
                long j4 = ((r47) obj).a;
                return new g30((int) (j4 >> 32), (int) (j4 & 4294967295L));
            case 26:
                g30 g30Var4 = (g30) obj;
                return new r47((((long) Math.round(g30Var4.a)) << 32) | (((long) Math.round(g30Var4.b)) & 4294967295L));
            case 27:
                long j5 = ((a57) obj).a;
                return new g30((int) (j5 >> 32), (int) (j5 & 4294967295L));
            case 28:
                g30 g30Var5 = (g30) obj;
                int iRound = Math.round(g30Var5.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(g30Var5.b);
                return new a57((((long) iRound) << 32) | (((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L));
            default:
                b1d b1dVar = (b1d) obj;
                return new i30(b1dVar.a, b1dVar.b, b1dVar.c, b1dVar.d);
        }
    }
}
