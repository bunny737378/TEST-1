package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class wlc extends zg1 {
    public final /* synthetic */ byte f;
    public final gt5 g;
    public final gt5 h;
    public final ati i;
    public final gt5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wlc(ati atiVar, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, fu5 fu5Var, byte b) {
        super(atiVar, gt5Var2, fu5Var);
        this.f = b;
        this.i = atiVar;
        this.g = gt5Var;
        this.h = gt5Var2;
        this.j = gt5Var3;
    }

    @Override // defpackage.zg1
    public final void a() {
        String strL;
        String str;
        byte b = this.f;
        gt5 gt5Var = this.j;
        switch (b) {
            case 0:
                Set set = ((xlc) this.i).c;
                ArrayList arrayList = new ArrayList();
                for (Object obj : set) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                Set setD1 = ql2.D1(arrayList);
                if (setD1.isEmpty()) {
                    qe8 qe8Var = qe8.DEBUG;
                    skc skcVar = new skc(qe8Var, (byte) 8);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8 se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                str = (String) skcVar.b();
                                Log.d(strL, str);
                            }
                            this.g.j(mp4.q);
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            this.g.j(mp4.q);
                            break;
                        case 3:
                            se8 se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            this.g.j(mp4.q);
                            break;
                        case 4:
                            se8 se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            this.g.j(mp4.q);
                            break;
                        case 5:
                            se8 se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                                str = (String) skcVar.b();
                                Log.d(strL, str);
                            }
                            this.g.j(mp4.q);
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            this.g.j(mp4.q);
                            break;
                        case 7:
                            se8 se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            this.g.j(mp4.q);
                            break;
                        case 8:
                            se8 se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                                str = (String) skcVar.b();
                                Log.d(strL, str);
                            }
                            this.g.j(mp4.q);
                            break;
                        case 9:
                            se8 se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                                str = (String) skcVar.b();
                                Log.d(strL, str);
                            }
                            this.g.j(mp4.q);
                            break;
                        case 10:
                            se8 se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            this.g.j(mp4.q);
                            break;
                        case 11:
                            se8 se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            this.g.j(mp4.q);
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            this.g.j(mp4.q);
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8 se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            this.g.j(mp4.q);
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            this.g.j(mp4.q);
                            break;
                        default:
                            qp3.c();
                            break;
                    }
                } else {
                    ((sh1) gt5Var).j(new xva(this, setD1, (byte) 17));
                    break;
                }
                break;
            default:
                ((sh1) gt5Var).j(new dmc(this, (byte) 1));
                break;
        }
    }

    @Override // defpackage.zg1
    public final String c() {
        switch (this.f) {
            case 0:
                return "Error when fetching products";
            default:
                return "Error when querying purchases";
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0383  */
    /* JADX WARN: Code duplicated, block: B:103:0x0397  */
    /* JADX WARN: Code duplicated, block: B:105:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:106:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:108:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:109:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:110:0x03da  */
    /* JADX WARN: Code duplicated, block: B:112:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:113:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:115:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:116:0x0411  */
    /* JADX WARN: Code duplicated, block: B:118:0x041b  */
    /* JADX WARN: Code duplicated, block: B:119:0x042e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0438  */
    /* JADX WARN: Code duplicated, block: B:122:0x0442  */
    /* JADX WARN: Code duplicated, block: B:125:0x045d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0460  */
    /* JADX WARN: Code duplicated, block: B:130:0x046a  */
    /* JADX WARN: Code duplicated, block: B:170:0x05da  */
    /* JADX WARN: Code duplicated, block: B:172:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:175:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:216:0x0482 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x04ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x04b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x04d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x04f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0511 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x052b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0554 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x056e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x058c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x05aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x05b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0487 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x04c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x04df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x04fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x051b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0535 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x055e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x0578 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0596 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x05bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x05ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x060e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x062b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0635 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0652 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0670 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x068e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x06a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x06c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x06d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x06eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0709 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0727 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0732 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0604 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0618 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x063f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x065c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x067a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0698 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x06b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x06db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x06f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x0713 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x073c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x018c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0191  */
    /* JADX WARN: Code duplicated, block: B:48:0x019c  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x0201  */
    /* JADX WARN: Code duplicated, block: B:60:0x020b  */
    /* JADX WARN: Code duplicated, block: B:61:0x021f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0229  */
    /* JADX WARN: Code duplicated, block: B:64:0x023d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0247  */
    /* JADX WARN: Code duplicated, block: B:67:0x025b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0266  */
    /* JADX WARN: Code duplicated, block: B:70:0x0270  */
    /* JADX WARN: Code duplicated, block: B:71:0x0283  */
    /* JADX WARN: Code duplicated, block: B:73:0x028d  */
    /* JADX WARN: Code duplicated, block: B:74:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:76:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:77:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x0304  */
    /* JADX WARN: Code duplicated, block: B:88:0x0309  */
    /* JADX WARN: Code duplicated, block: B:89:0x0314  */
    /* JADX WARN: Code duplicated, block: B:91:0x031e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0332  */
    /* JADX WARN: Code duplicated, block: B:93:0x033d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0347  */
    /* JADX WARN: Code duplicated, block: B:96:0x035b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0365  */
    /* JADX WARN: Code duplicated, block: B:99:0x0379  */
    @Override // defpackage.zg1
    public final void d(Object obj) {
        String strL;
        String str;
        qe8 qe8Var;
        ulc ulcVar;
        se8 se8Var;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        List listB;
        List<jtb> listA;
        List<ooi> list;
        qe8 qe8Var2;
        rkc rkcVar;
        se8 se8Var11;
        String strL2;
        Object objB;
        se8 se8Var12;
        se8 se8Var13;
        se8 se8Var14;
        se8 se8Var15;
        se8 se8Var16;
        se8 se8Var17;
        se8 se8Var18;
        se8 se8Var19;
        se8 se8Var20;
        qe8 qe8Var3;
        vlc vlcVar;
        se8 se8Var21;
        String strL3;
        Object objB2;
        se8 se8Var22;
        se8 se8Var23;
        se8 se8Var24;
        se8 se8Var25;
        se8 se8Var26;
        se8 se8Var27;
        se8 se8Var28;
        se8 se8Var29;
        se8 se8Var30;
        qe8 qe8Var4;
        ulc ulcVar2;
        se8 se8Var31;
        String strL4;
        String str2;
        se8 se8Var32;
        se8 se8Var33;
        se8 se8Var34;
        se8 se8Var35;
        se8 se8Var36;
        se8 se8Var37;
        se8 se8Var38;
        se8 se8Var39;
        se8 se8Var40;
        byte b = this.f;
        gt5 gt5Var = this.g;
        switch (b) {
            case 0:
                slc slcVar = (slc) obj;
                slcVar.getClass();
                qe8 qe8Var5 = qe8.DEBUG;
                rkc rkcVar2 = new rkc(qe8Var5, this, (byte) 1);
                int[] iArr = ye8.a;
                switch (iArr[qe8Var5.ordinal()]) {
                    case 1:
                        se8 se8Var41 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var41) <= 0) {
                            strL = bjb.l(se8Var41, new StringBuilder("[Purchases] - "));
                            str = (String) rkcVar2.b();
                            Log.d(strL, str);
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            for (jtb jtbVar : listA) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB2 = slcVar.b();
                        list = listB2.isEmpty() ? null : listB2;
                        if (list != null) {
                            for (ooi ooiVar : list) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA2 = slcVar.a();
                        listA2.getClass();
                        gt5Var.j(h7e.q0(listA2));
                        break;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) rkcVar2.b());
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB3 = slcVar.b();
                        if (listB3.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA3 = slcVar.a();
                        listA3.getClass();
                        gt5Var.j(h7e.q0(listA3));
                        break;
                    case 3:
                        se8 se8Var42 = se8.WARN;
                        if (m23.a.compareTo(se8Var42) <= 0) {
                            Log.w(bjb.l(se8Var42, new StringBuilder("[Purchases] - ")), (String) rkcVar2.b());
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB4 = slcVar.b();
                        if (listB4.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA4 = slcVar.a();
                        listA4.getClass();
                        gt5Var.j(h7e.q0(listA4));
                        break;
                    case 4:
                        se8 se8Var43 = se8.INFO;
                        if (m23.a.compareTo(se8Var43) <= 0) {
                            Log.i(bjb.l(se8Var43, new StringBuilder("[Purchases] - ")), (String) rkcVar2.b());
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB5 = slcVar.b();
                        if (listB5.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA5 = slcVar.a();
                        listA5.getClass();
                        gt5Var.j(h7e.q0(listA5));
                        break;
                    case 5:
                        se8 se8Var44 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var44) <= 0) {
                            strL = bjb.l(se8Var44, new StringBuilder("[Purchases] - "));
                            str = (String) rkcVar2.b();
                            Log.d(strL, str);
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB6 = slcVar.b();
                        if (listB6.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA6 = slcVar.a();
                        listA6.getClass();
                        gt5Var.j(h7e.q0(listA6));
                        break;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) rkcVar2.b());
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB7 = slcVar.b();
                        if (listB7.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA7 = slcVar.a();
                        listA7.getClass();
                        gt5Var.j(h7e.q0(listA7));
                        break;
                    case 7:
                        se8 se8Var45 = se8.INFO;
                        if (m23.a.compareTo(se8Var45) <= 0) {
                            Log.i(bjb.l(se8Var45, new StringBuilder("[Purchases] - ")), (String) rkcVar2.b());
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB8 = slcVar.b();
                        if (listB8.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA8 = slcVar.a();
                        listA8.getClass();
                        gt5Var.j(h7e.q0(listA8));
                        break;
                    case 8:
                        se8 se8Var46 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var46) <= 0) {
                            strL = bjb.l(se8Var46, new StringBuilder("[Purchases] - "));
                            str = (String) rkcVar2.b();
                            Log.d(strL, str);
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB9 = slcVar.b();
                        if (listB9.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA9 = slcVar.a();
                        listA9.getClass();
                        gt5Var.j(h7e.q0(listA9));
                        break;
                    case 9:
                        se8 se8Var47 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var47) <= 0) {
                            strL = bjb.l(se8Var47, new StringBuilder("[Purchases] - "));
                            str = (String) rkcVar2.b();
                            Log.d(strL, str);
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB10 = slcVar.b();
                        if (listB10.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA10 = slcVar.a();
                        listA10.getClass();
                        gt5Var.j(h7e.q0(listA10));
                        break;
                    case 10:
                        se8 se8Var48 = se8.WARN;
                        if (m23.a.compareTo(se8Var48) <= 0) {
                            Log.w(bjb.l(se8Var48, new StringBuilder("[Purchases] - ")), (String) rkcVar2.b());
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB11 = slcVar.b();
                        if (listB11.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA11 = slcVar.a();
                        listA11.getClass();
                        gt5Var.j(h7e.q0(listA11));
                        break;
                    case 11:
                        se8 se8Var49 = se8.WARN;
                        if (m23.a.compareTo(se8Var49) <= 0) {
                            Log.w(bjb.l(se8Var49, new StringBuilder("[Purchases] - ")), (String) rkcVar2.b());
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB12 = slcVar.b();
                        if (listB12.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA12 = slcVar.a();
                        listA12.getClass();
                        gt5Var.j(h7e.q0(listA12));
                        break;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) rkcVar2.b());
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB13 = slcVar.b();
                        if (listB13.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA13 = slcVar.a();
                        listA13.getClass();
                        gt5Var.j(h7e.q0(listA13));
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var50 = se8.WARN;
                        if (m23.a.compareTo(se8Var50) <= 0) {
                            Log.w(bjb.l(se8Var50, new StringBuilder("[Purchases] - ")), (String) rkcVar2.b());
                        }
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB14 = slcVar.b();
                        if (listB14.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA14 = slcVar.a();
                        listA14.getClass();
                        gt5Var.j(h7e.q0(listA14));
                        break;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) rkcVar2.b());
                        qe8Var = qe8.PURCHASE;
                        ulcVar = new ulc(qe8Var, slcVar, (byte) 0);
                        switch (iArr[qe8Var.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ulcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) ulcVar.b());
                                break;
                            default:
                                qp3.c();
                                break;
                        }
                        listB = slcVar.b();
                        listB.getClass();
                        if (listB.isEmpty()) {
                            listB = null;
                        }
                        if (listB != null) {
                            qe8Var4 = qe8.INFO;
                            ulcVar2 = new ulc(qe8Var4, slcVar, (byte) 1);
                            switch (iArr[qe8Var4.ordinal()]) {
                                case 1:
                                    se8Var31 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var31) <= 0) {
                                        strL4 = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 3:
                                    se8Var32 = se8.WARN;
                                    if (m23.a.compareTo(se8Var32) <= 0) {
                                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 4:
                                    se8Var33 = se8.INFO;
                                    if (m23.a.compareTo(se8Var33) <= 0) {
                                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 5:
                                    se8Var34 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var34) <= 0) {
                                        strL4 = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case 7:
                                    se8Var35 = se8.INFO;
                                    if (m23.a.compareTo(se8Var35) <= 0) {
                                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 8:
                                    se8Var36 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var36) <= 0) {
                                        strL4 = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 9:
                                    se8Var37 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var37) <= 0) {
                                        strL4 = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                                        str2 = (String) ulcVar2.b();
                                        Log.d(strL4, str2);
                                    }
                                    break;
                                case 10:
                                    se8Var38 = se8.WARN;
                                    if (m23.a.compareTo(se8Var38) <= 0) {
                                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 11:
                                    se8Var39 = se8.WARN;
                                    if (m23.a.compareTo(se8Var39) <= 0) {
                                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var40 = se8.WARN;
                                    if (m23.a.compareTo(se8Var40) <= 0) {
                                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) ulcVar2.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ulcVar2.b());
                                    break;
                                default:
                                    qp3.c();
                                    break;
                            }
                        }
                        listA = slcVar.a();
                        if (listA.isEmpty()) {
                            listA = null;
                        }
                        if (listA != null) {
                            while (r0.hasNext()) {
                                qe8Var3 = qe8.PURCHASE;
                                vlcVar = new vlc(qe8Var3, jtbVar, (byte) 0);
                                switch (ye8.a[qe8Var3.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            strL3 = bjb.l(se8Var21, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i(bjb.l(se8Var23, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            strL3 = bjb.l(se8Var24, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i(bjb.l(se8Var25, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            strL3 = bjb.l(se8Var26, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            strL3 = bjb.l(se8Var27, new StringBuilder("[Purchases] - "));
                                            objB2 = vlcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w(bjb.l(se8Var28, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w(bjb.l(se8Var29, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w(bjb.l(se8Var30, new StringBuilder("[Purchases] - ")), (String) vlcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) vlcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL3, (String) objB2);
                            }
                        }
                        List listB15 = slcVar.b();
                        if (listB15.isEmpty()) {
                        }
                        if (list != null) {
                            while (r0.hasNext()) {
                                qe8Var2 = qe8.INFO;
                                rkcVar = new rkc(qe8Var2, ooiVar, this);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var11 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            strL2 = bjb.l(se8Var11, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 3:
                                        se8Var12 = se8.WARN;
                                        if (m23.a.compareTo(se8Var12) <= 0) {
                                            Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 4:
                                        se8Var13 = se8.INFO;
                                        if (m23.a.compareTo(se8Var13) <= 0) {
                                            Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 5:
                                        se8Var14 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var14) <= 0) {
                                            strL2 = bjb.l(se8Var14, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case 7:
                                        se8Var15 = se8.INFO;
                                        if (m23.a.compareTo(se8Var15) <= 0) {
                                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 8:
                                        se8Var16 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var16) <= 0) {
                                            strL2 = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 9:
                                        se8Var17 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var17) <= 0) {
                                            strL2 = bjb.l(se8Var17, new StringBuilder("[Purchases] - "));
                                            objB = rkcVar.b();
                                            break;
                                        }
                                        break;
                                    case 10:
                                        se8Var18 = se8.WARN;
                                        if (m23.a.compareTo(se8Var18) <= 0) {
                                            Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 11:
                                        se8Var19 = se8.WARN;
                                        if (m23.a.compareTo(se8Var19) <= 0) {
                                            Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var20 = se8.WARN;
                                        if (m23.a.compareTo(se8Var20) <= 0) {
                                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                        } else {
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                            continue;
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        qp3.c();
                                        break;
                                }
                                Log.d(strL2, (String) objB);
                            }
                        }
                        List listA15 = slcVar.a();
                        listA15.getClass();
                        gt5Var.j(h7e.q0(listA15));
                        break;
                    default:
                        qp3.c();
                        break;
                }
                break;
            default:
                Map map = (Map) obj;
                map.getClass();
                gt5Var.j(map);
                break;
        }
    }
}
