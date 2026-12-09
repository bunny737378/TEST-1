package defpackage;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i2b implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ i2b(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x050a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0513  */
    /* JADX WARN: Code duplicated, block: B:183:0x0516 A[Catch: all -> 0x0525, TryCatch #1 {, blocks: (B:167:0x04f5, B:169:0x04f9, B:173:0x0504, B:178:0x050d, B:183:0x0516, B:185:0x0522), top: B:248:0x04f5 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0522 A[Catch: all -> 0x0525, TRY_LEAVE, TryCatch #1 {, blocks: (B:167:0x04f5, B:169:0x04f9, B:173:0x0504, B:178:0x050d, B:183:0x0516, B:185:0x0522), top: B:248:0x04f5 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x070e  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String strL;
        String str;
        m64 m64Var;
        boolean z;
        boolean z2;
        boolean z3;
        ss7 ss7VarH;
        boolean z4;
        int i = 18;
        int i2 = 16;
        int i3 = 15;
        int i4 = 4;
        byte b = 20;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 1;
        switch (this.q) {
            case 0:
                e4a e4aVar = (e4a) this.t;
                ((kib) obj).v(new u00((ArrayList) this.u, b3));
                e4aVar.getValue();
                return woi.a;
            case 1:
                npb npbVar = (npb) this.t;
                mpb mpbVar = (mpb) this.u;
                bjd bjdVar = (bjd) obj;
                bjdVar.getClass();
                npbVar.b.K(bjdVar, mpbVar);
                return woi.a;
            case 2:
                vkc vkcVar = (vkc) this.t;
                pq6 pq6Var = (pq6) this.u;
                ((Boolean) obj).getClass();
                final bm2 bm2Var = vkcVar.I;
                final boolean zF = vkcVar.f();
                final boolean z5 = vkcVar.M.a().b;
                lkc lkcVar = new lkc(pq6Var, (byte) 0);
                lkc lkcVar2 = new lkc(pq6Var, b3);
                bm2Var.getClass();
                qe8 qe8Var = qe8.DEBUG;
                ji1 ji1Var = new ji1(qe8Var, (byte) 6);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) ji1Var.b();
                            Log.d(strL, str);
                        }
                        Date date = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF = ((it6) bm2Var.u).f();
                        final yh1 yh1Var = new yh1((Object) bm2Var, (Object) date, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var2 = new yh1((Object) bm2Var, (Object) date, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var3 = yh1Var;
                                yh1 yh1Var4 = yh1Var2;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var3, yh1Var4, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var3, yh1Var4);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var3, yh1Var4);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var4 = yh1Var4;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var3 = yh1Var3;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var2, (byte) 13), strF);
                        return woi.a;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                        Date date2 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF2 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var3 = new yh1((Object) bm2Var, (Object) date2, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var4 = new yh1((Object) bm2Var, (Object) date2, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF2;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var5 = yh1Var3;
                                yh1 yh1Var6 = yh1Var4;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var5, yh1Var6, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var5, yh1Var6);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var5, yh1Var6);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var6 = yh1Var6;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var5 = yh1Var5;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var4, (byte) 13), strF2);
                        return woi.a;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                        }
                        Date date3 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF3 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var5 = new yh1((Object) bm2Var, (Object) date3, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var6 = new yh1((Object) bm2Var, (Object) date3, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF3;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var7 = yh1Var5;
                                yh1 yh1Var8 = yh1Var6;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var7, yh1Var8, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var7, yh1Var8);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var7, yh1Var8);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var8 = yh1Var8;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var7 = yh1Var7;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var6, (byte) 13), strF3);
                        return woi.a;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                        }
                        Date date4 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF4 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var7 = new yh1((Object) bm2Var, (Object) date4, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var8 = new yh1((Object) bm2Var, (Object) date4, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF4;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var9 = yh1Var7;
                                yh1 yh1Var10 = yh1Var8;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var9, yh1Var10, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var9, yh1Var10);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var9, yh1Var10);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var10 = yh1Var10;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var9 = yh1Var9;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var8, (byte) 13), strF4);
                        return woi.a;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) ji1Var.b();
                            Log.d(strL, str);
                        }
                        Date date5 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF5 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var9 = new yh1((Object) bm2Var, (Object) date5, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var10 = new yh1((Object) bm2Var, (Object) date5, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF5;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var11 = yh1Var9;
                                yh1 yh1Var12 = yh1Var10;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var11, yh1Var12, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var11, yh1Var12);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var11, yh1Var12);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var12 = yh1Var12;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var11 = yh1Var11;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var10, (byte) 13), strF5);
                        return woi.a;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                        Date date6 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF6 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var11 = new yh1((Object) bm2Var, (Object) date6, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var12 = new yh1((Object) bm2Var, (Object) date6, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF6;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var13 = yh1Var11;
                                yh1 yh1Var14 = yh1Var12;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var13, yh1Var14, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var13, yh1Var14);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var13, yh1Var14);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var14 = yh1Var14;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var13 = yh1Var13;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var12, (byte) 13), strF6);
                        return woi.a;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                        }
                        Date date7 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF7 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var13 = new yh1((Object) bm2Var, (Object) date7, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var14 = new yh1((Object) bm2Var, (Object) date7, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF7;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var15 = yh1Var13;
                                yh1 yh1Var16 = yh1Var14;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var15, yh1Var16, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var15, yh1Var16);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var15, yh1Var16);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var16 = yh1Var16;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var15 = yh1Var15;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var14, (byte) 13), strF7);
                        return woi.a;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) ji1Var.b();
                            Log.d(strL, str);
                        }
                        Date date8 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF8 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var15 = new yh1((Object) bm2Var, (Object) date8, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var16 = new yh1((Object) bm2Var, (Object) date8, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF8;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var17 = yh1Var15;
                                yh1 yh1Var18 = yh1Var16;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var17, yh1Var18, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var17, yh1Var18);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var17, yh1Var18);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var18 = yh1Var18;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var17 = yh1Var17;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var16, (byte) 13), strF8);
                        return woi.a;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) ji1Var.b();
                            Log.d(strL, str);
                        }
                        Date date9 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF9 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var17 = new yh1((Object) bm2Var, (Object) date9, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var18 = new yh1((Object) bm2Var, (Object) date9, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF9;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var19 = yh1Var17;
                                yh1 yh1Var110 = yh1Var18;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var19, yh1Var110, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var19, yh1Var110);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var19, yh1Var110);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var110 = yh1Var110;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var19 = yh1Var19;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var18, (byte) 13), strF9);
                        return woi.a;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                        }
                        Date date10 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF10 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var19 = new yh1((Object) bm2Var, (Object) date10, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var110 = new yh1((Object) bm2Var, (Object) date10, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF10;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var111 = yh1Var19;
                                yh1 yh1Var112 = yh1Var110;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var111, yh1Var112, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var111, yh1Var112);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var111, yh1Var112);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var112 = yh1Var112;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var111 = yh1Var111;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var110, (byte) 13), strF10);
                        return woi.a;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                        }
                        Date date11 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF11 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var111 = new yh1((Object) bm2Var, (Object) date11, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var112 = new yh1((Object) bm2Var, (Object) date11, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF11;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var113 = yh1Var111;
                                yh1 yh1Var114 = yh1Var112;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var113, yh1Var114, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var113, yh1Var114);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var113, yh1Var114);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var114 = yh1Var114;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var113 = yh1Var113;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var112, (byte) 13), strF11);
                        return woi.a;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                        Date date12 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF12 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var113 = new yh1((Object) bm2Var, (Object) date12, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var114 = new yh1((Object) bm2Var, (Object) date12, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF12;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var115 = yh1Var113;
                                yh1 yh1Var116 = yh1Var114;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var115, yh1Var116, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var115, yh1Var116);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var115, yh1Var116);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var116 = yh1Var116;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var115 = yh1Var115;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var114, (byte) 13), strF12);
                        return woi.a;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ji1Var.b());
                        }
                        Date date13 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF13 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var115 = new yh1((Object) bm2Var, (Object) date13, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var116 = new yh1((Object) bm2Var, (Object) date13, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF13;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var117 = yh1Var115;
                                yh1 yh1Var118 = yh1Var116;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var117, yh1Var118, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var117, yh1Var118);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var117, yh1Var118);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var118 = yh1Var118;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var117 = yh1Var117;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var116, (byte) 13), strF13);
                        return woi.a;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ji1Var.b());
                        Date date14 = new Date();
                        m64Var = (m64) bm2Var.x;
                        if (m64Var != null) {
                            m64Var.c(e64.SYNC_PURCHASES_STARTED, np4.q);
                        }
                        final String strF14 = ((it6) bm2Var.u).f();
                        final yh1 yh1Var117 = new yh1((Object) bm2Var, (Object) date14, (Object) lkcVar, (byte) 15);
                        final yh1 yh1Var118 = new yh1((Object) bm2Var, (Object) date14, (Object) lkcVar2, (byte) 16);
                        ((vg1) bm2Var.t).n(new gt5() { // from class: etg
                            @Override // defpackage.gt5
                            public final Object j(Object obj2) {
                                List list = (List) obj2;
                                list.getClass();
                                boolean zIsEmpty = list.isEmpty();
                                bm2 bm2Var2 = bm2Var;
                                String str2 = strF14;
                                boolean z6 = z5;
                                boolean z7 = zF;
                                yh1 yh1Var119 = yh1Var117;
                                yh1 yh1Var1110 = yh1Var118;
                                if (zIsEmpty) {
                                    ((am3) bm2Var2.v).d(str2, ou1.CACHED_OR_FETCHED, z6, z7, false, new j27(yh1Var119, yh1Var1110, (byte) 27));
                                } else {
                                    wag wagVar = (wag) ql2.S0(list);
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        wag wagVar2 = (wag) it.next();
                                        rzc rzcVar = new rzc(wagVar2.b(), Long.valueOf(wagVar2.d()), wagVar2.f(), wagVar2.a());
                                        aca acaVar = (aca) bm2Var2.w;
                                        String strE = wagVar2.e();
                                        kob kobVar = kob.RESTORE;
                                        ArrayList arrayList2 = arrayList;
                                        ftg ftgVar = new ftg(wagVar2, wagVar, arrayList2, bm2Var2, str2, z6, z7, yh1Var119, yh1Var1110);
                                        arrayList = arrayList2;
                                        wag wagVar3 = wagVar;
                                        ftg ftgVar2 = new ftg(arrayList, wagVar2, wagVar3, bm2Var2, str2, z6, z7, yh1Var119, yh1Var1110);
                                        wagVar = wagVar3;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        Boolean boolH = wagVar2.h();
                                        strE.getClass();
                                        kobVar.getClass();
                                        String str3 = str2;
                                        acaVar.f(str3, strE, z9, rzcVar, kobVar, hjc.UNSPECIFIED_STATE, new mf((Object) acaVar, (Object) strE, (Object) boolH, (Object) ftgVar, (byte) 28), new mi9((Object) acaVar, (Object) strE, (Object) boolH, (Object) str3, (Object) ftgVar, (Object) ftgVar2, (byte) 6));
                                        yh1Var1110 = yh1Var1110;
                                        str2 = str3;
                                        z7 = z9;
                                        it = it;
                                        yh1Var119 = yh1Var119;
                                        z6 = z8;
                                    }
                                }
                                return woi.a;
                            }
                        }, new iqd((Object) yh1Var118, (byte) 13), strF14);
                        return woi.a;
                    default:
                        qp3.c();
                        return null;
                }
            case 3:
                vkc vkcVar2 = (vkc) this.t;
                gt5 gt5Var = (gt5) this.u;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                synchronized (vkcVar2.i0) {
                    if (zBooleanValue) {
                        if (vkcVar2.j0) {
                            z = true;
                        } else {
                            vkcVar2.w.getClass();
                            z = false;
                        }
                        if (z || vkcVar2.j0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z || vkcVar2.j0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z2) {
                            vkcVar2.k0.add(new okc(gt5Var));
                        }
                        if (z3) {
                            vkcVar2.j0 = true;
                        }
                        break;
                    } else {
                        z = false;
                        if (z) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (!z2) {
                            vkcVar2.k0.add(new okc(gt5Var));
                        }
                        if (z3) {
                            vkcVar2.j0 = true;
                        }
                        break;
                    }
                    throw th;
                }
                if (z2) {
                    gt5Var.j(Boolean.FALSE);
                } else if (z3) {
                    it6 it6Var = vkcVar2.w;
                    at6 at6Var = at6.a;
                    at6 at6VarQ = gq4.Q();
                    mkc mkcVar = new mkc(vkcVar2, (byte) 0);
                    it6Var.getClass();
                    at6VarQ.getClass();
                    if (it6Var.f().equals("$RC_PREVIEW_MODE_USER")) {
                        ujc ujcVar = new ujc(wjc.UnsupportedError, "Operation not supported in UI preview mode");
                        ayc.w(ujcVar);
                        mkcVar.j(ujcVar);
                    } else {
                        mkcVar.j(new ujc(wjc.ConfigurationError, "IAM login is not enabled."));
                    }
                }
                return woi.a;
            case 4:
                r13 r13Var = (r13) this.t;
                z3a z3aVar = (z3a) this.u;
                r13Var.B(obj);
                if (z3aVar != null) {
                    z3aVar.a(obj);
                }
                return woi.a;
            case 5:
                ns7 ns7Var = (ns7) this.t;
                e03 e03Var = (e03) this.u;
                v2d v2dVar = new v2d(e03Var, (byte) 0);
                if (ns7Var != null && (ss7VarH = ns7Var.h()) != null) {
                    ss7VarH.a(v2dVar);
                }
                if (ns7Var == null) {
                    cs7 cs7Var = cs7.ON_RESUME;
                    e03Var.getClass();
                    e03Var.t = cs7Var.a();
                    e03Var.a();
                }
                return new js7(ns7Var, v2dVar, e03Var, b3);
            case 6:
                final c0j c0jVar = (c0j) this.t;
                final Object obj2 = this.u;
                y3a y3aVar = c0jVar.a().b;
                Object objG = y3aVar.g(obj2);
                if (objG == null) {
                    objG = new a0j(obj2);
                    y3aVar.m(obj2, objG);
                }
                final a0j a0jVar = (a0j) objG;
                a0jVar.c++;
                return new ch(new AutoCloseable() { // from class: zzi
                    @Override // java.lang.AutoCloseable
                    public final void close() {
                        a0j a0jVar2 = a0jVar;
                        int i6 = a0jVar2.c - 1;
                        a0jVar2.c = i6;
                        if (!a0jVar2.d || i6 > 0) {
                            return;
                        }
                        c0jVar.a().e(obj2);
                    }
                }, (byte) 4);
            case 7:
                final c0j c0jVar2 = (c0j) this.t;
                ss7 ss7Var = (ss7) this.u;
                final akd akdVar = akd.S;
                y3a y3aVar2 = c0jVar2.a().b;
                Object objG2 = y3aVar2.g(akdVar);
                if (objG2 == null) {
                    objG2 = new a0j(akdVar);
                    y3aVar2.m(akdVar, objG2);
                }
                final a0j a0jVar2 = (a0j) objG2;
                a0jVar2.c++;
                return new js7(new AutoCloseable() { // from class: zzi
                    @Override // java.lang.AutoCloseable
                    public final void close() {
                        a0j a0jVar3 = a0jVar2;
                        int i6 = a0jVar3.c - 1;
                        a0jVar3.c = i6;
                        if (!a0jVar3.d || i6 > 0) {
                            return;
                        }
                        c0jVar2.a().e(akdVar);
                    }
                }, ss7Var, c0jVar2, b2);
            case 8:
                bt5 bt5Var = (bt5) this.t;
                et5 et5Var = (et5) this.u;
                synchronized (bt5Var.c) {
                    z4 = bt5Var.f;
                }
                return z4 ? new sw((byte) 3) : new ch(new r9d(bt5Var, et5Var), (byte) 5);
            case 9:
                oy5 oy5Var = (oy5) this.t;
                uid uidVar = (uid) this.u;
                yid yidVar = (yid) obj;
                yidVar.getClass();
                sz5 sz5Var = oy5Var.c;
                bg2 bg2Var = uidVar.b;
                wid.f(yidVar, sz5Var, bg2Var);
                i06 i06Var = oy5Var.d;
                if (i06Var != null) {
                    wid.g(yidVar, i06Var, bg2Var);
                }
                jz5 jz5Var = oy5Var.e;
                if (jz5Var != null) {
                    float f = jz5Var.e;
                    float f2 = jz5Var.d;
                    wid.e(yidVar, jz5Var);
                    yidVar.d(f2, "interactionRefractionMultiplier");
                    yidVar.d(f, "interactionWhitePointDelta");
                    float f3 = 0.0f;
                    if (jz5Var.b > 0.0f && (f2 != 1.0f || f != 0.0f)) {
                        f3 = 1.0f;
                    }
                    yidVar.d(f3, "interactionOpticalActive");
                }
                return woi.a;
            case 10:
                eaf eafVar = (eaf) this.t;
                p8f p8fVar = (p8f) this.u;
                okf okfVar = (okf) obj;
                okfVar.getClass();
                okfVar.a = eafVar;
                okfVar.b = p8fVar;
                okfVar.c = k60.q;
                return woi.a;
            case 11:
                kib.s((kib) obj, (lib) this.t, 0, 0, ((srf) this.u).T, 4);
                return woi.a;
            case 12:
                ovg ovgVar = (ovg) this.t;
                mvg mvgVar = (mvg) this.u;
                bjd bjdVar2 = (bjd) obj;
                bjdVar2.getClass();
                ovgVar.b.K(bjdVar2, mvgVar);
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ryh ryhVar = (ryh) this.t;
                k60 k60Var = (k60) this.u;
                g7i g7iVar = (g7i) obj;
                g7iVar.getClass();
                g7iVar.a = ryhVar;
                g7iVar.b = k60Var;
                g7iVar.c = true;
                return woi.a;
            case 14:
                i53.A((hc3) this.t, null, lc3.v, new ogi((qgi) this.u, null), 1);
                return new l86((byte) 1);
            case 15:
                znk znkVar = (znk) this.t;
                ((o5e) znkVar).j0(new pzf(new i2b(Thread.currentThread(), (hc3) this.u, (byte) 18)));
                return new ch(znkVar, (byte) 6);
            case 16:
                qgi qgiVar = (qgi) this.t;
                ngi ngiVar = (ngi) this.u;
                qgiVar.i.add(ngiVar);
                return new cv0(qgiVar, ngiVar, (byte) 7);
            case 17:
                qgi qgiVar2 = (qgi) this.t;
                rgi rgiVar = (rgi) this.u;
                qgiVar2.j.add(rgiVar);
                return new cv0(qgiVar2, rgiVar, (byte) 6);
            case 18:
                Thread thread = (Thread) this.t;
                hc3 hc3Var = (hc3) this.u;
                et5 et5Var2 = (et5) obj;
                if (thread == Thread.currentThread()) {
                    et5Var2.b();
                } else {
                    i53.A(hc3Var, null, null, new dk1(et5Var2, null, (byte) 6), 3);
                }
                return woi.a;
            case 19:
                y9e y9eVar = (y9e) this.t;
                qki qkiVar = (qki) this.u;
                tki tkiVar = (tki) obj;
                synchronized (((fvg) y9eVar.t)) {
                    boolean zA = tkiVar.a();
                    ch8 ch8Var = (ch8) y9eVar.u;
                    if (zA) {
                    }
                }
                return woi.a;
            case 20:
                mak makVar = (mak) this.t;
                View view = (View) this.u;
                makVar.a(view);
                return new cv0(makVar, view, (byte) 8);
            case 21:
                sck sckVar = (sck) this.t;
                rck rckVar = (rck) this.u;
                bjd bjdVar3 = (bjd) obj;
                bjdVar3.getClass();
                sckVar.b.K(bjdVar3, rckVar);
                return woi.a;
            case 22:
                dck dckVar = (dck) this.t;
                String str2 = (String) this.u;
                bjd bjdVar4 = (bjd) obj;
                bjdVar4.getClass();
                jjd jjdVarF0 = bjdVar4.f0("UPDATE workspec SET state=? WHERE id=?");
                try {
                    jjdVarF0.e(1, qgl.l0(dckVar));
                    jjdVarF0.A(2, str2);
                    jjdVarF0.Z();
                    return Integer.valueOf(zsk.J(bjdVar4));
                } finally {
                    jjdVarF0.close();
                }
            case 23:
                String str3 = (String) this.t;
                gdk gdkVar = (gdk) this.u;
                bjd bjdVar5 = (bjd) obj;
                bjdVar5.getClass();
                jjd jjdVarF1 = bjdVar5.f0("SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason, worker_class_name FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    jjdVarF1.A(1, str3);
                    ve0 ve0Var = new ve0(0);
                    ve0 ve0Var2 = new ve0(0);
                    while (jjdVarF1.Z()) {
                        String strL2 = jjdVarF1.L(0);
                        if (!ve0Var.containsKey(strL2)) {
                            ve0Var.put(strL2, new ArrayList());
                        }
                        String strL3 = jjdVarF1.L(0);
                        if (!ve0Var2.containsKey(strL3)) {
                            ve0Var2.put(strL3, new ArrayList());
                        }
                    }
                    jjdVarF1.reset();
                    gdkVar.b(bjdVar5, ve0Var);
                    gdkVar.a(bjdVar5, ve0Var2);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF1.Z()) {
                        String strL4 = jjdVarF1.L(i5);
                        dck dckVarR = qgl.R((int) jjdVarF1.getLong(1));
                        byte[] blob = jjdVarF1.getBlob(2);
                        ln3 ln3Var = ln3.b;
                        ln3 ln3VarU = ick.U(blob);
                        int i6 = (int) jjdVarF1.getLong(3);
                        int i7 = (int) jjdVarF1.getLong(i4);
                        long j = jjdVarF1.getLong(14);
                        long j2 = jjdVarF1.getLong(i3);
                        long j3 = jjdVarF1.getLong(i2);
                        k31 k31VarO = qgl.O((int) jjdVarF1.getLong(17));
                        long j4 = jjdVarF1.getLong(i);
                        long j5 = jjdVarF1.getLong(19);
                        int i8 = (int) jjdVarF1.getLong(20);
                        long j6 = jjdVarF1.getLong(21);
                        int i9 = (int) jjdVarF1.getLong(22);
                        String strL5 = jjdVarF1.L(23);
                        f63 f63Var = new f63(qgl.o0(jjdVarF1.getBlob(6)), qgl.P((int) jjdVarF1.getLong(5)), ((int) jjdVarF1.getLong(7)) != 0, ((int) jjdVarF1.getLong(8)) != 0, ((int) jjdVarF1.getLong(9)) != 0, ((int) jjdVarF1.getLong(10)) != 0, jjdVarF1.getLong(11), jjdVarF1.getLong(12), qgl.m(jjdVarF1.getBlob(13)));
                        Object objR = jk8.R(jjdVarF1.L(0), ve0Var);
                        objR.getClass();
                        List list = (List) objR;
                        Object objR2 = jk8.R(jjdVarF1.L(0), ve0Var2);
                        objR2.getClass();
                        arrayList.add(new adk(strL4, dckVarR, ln3VarU, j, j2, j3, f63Var, i6, k31VarO, j4, j5, i8, i7, j6, i9, list, strL5, (List) objR2));
                        i = 18;
                        i2 = 16;
                        i3 = 15;
                        i4 = 4;
                        i5 = 0;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF1.close();
                }
            case 24:
                ln3 ln3Var2 = (ln3) this.t;
                String str4 = (String) this.u;
                bjd bjdVar6 = (bjd) obj;
                bjdVar6.getClass();
                jjd jjdVarF2 = bjdVar6.f0("UPDATE workspec SET output=? WHERE id=?");
                try {
                    ln3 ln3Var3 = ln3.b;
                    jjdVarF2.f(1, ick.C0(ln3Var2));
                    jjdVarF2.A(2, str4);
                    jjdVarF2.Z();
                    return woi.a;
                } finally {
                    jjdVarF2.close();
                }
            case 25:
                gdk gdkVar2 = (gdk) this.t;
                bdk bdkVar = (bdk) this.u;
                bjd bjdVar7 = (bjd) obj;
                bjdVar7.getClass();
                gdkVar2.b.K(bjdVar7, bdkVar);
                return woi.a;
            case 26:
                idk idkVar = (idk) this.t;
                hdk hdkVar = (hdk) this.u;
                bjd bjdVar8 = (bjd) obj;
                bjdVar8.getClass();
                idkVar.b.K(bjdVar8, hdkVar);
                return woi.a;
            case 27:
                qfk qfkVar = (qfk) this.t;
                cz2 cz2Var = (cz2) this.u;
                x03 x03Var = (x03) obj;
                if (!qfkVar.u) {
                    ns7 ns7VarD = x03Var.d();
                    View view2 = x03Var.a;
                    ss7 ss7VarH2 = ns7VarD.h();
                    qfkVar.w = cz2Var;
                    if (qfkVar.v == null) {
                        if (e77.i(Looper.myLooper(), view2.getHandler().getLooper())) {
                            qfkVar.v = ss7VarH2;
                            ss7VarH2.a(qfkVar);
                        } else {
                            view2.post(new xh1(qfkVar, ss7VarH2, b));
                        }
                    } else if (ss7VarH2.i.compareTo(ds7.u) >= 0) {
                        qfkVar.t.C(new cz2(-1723985096, true, new sl3(qfkVar, x03Var, cz2Var, b2)));
                    }
                }
                return woi.a;
            case 28:
                ((kib) obj).g((lib) this.t, 0, 0, ((dhk) this.u).G);
                return woi.a;
            default:
                ((kib) obj).g((lib) this.t, 0, 0, ((ehk) this.u).G);
                return woi.a;
        }
    }
}
