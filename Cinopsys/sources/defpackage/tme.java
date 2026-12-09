package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.text.DateTimePatternGenerator;
import android.icu.util.ULocale;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class tme extends pzi {
    public final sje b;
    public final cme c;
    public final gle d;
    public final hg7 e;
    public final l7h f;
    public final bjg g;
    public final is h;
    public final n5g i;
    public final oyc j;
    public final ef8 k;
    public final tje l;
    public edh m;
    public rub n;
    public zme o;
    public String p;
    public mje q;
    public k3b r;
    public p4g s;
    public p4g t;
    public p4g u;
    public kb0 v;
    public p4g w;
    public p4g x;
    public boolean y;

    public tme(sje sjeVar, cme cmeVar, gle gleVar, hg7 hg7Var, l7h l7hVar, bjg bjgVar, is isVar) {
        boolean z;
        this.b = sjeVar;
        this.c = cmeVar;
        this.d = gleVar;
        this.e = hg7Var;
        this.f = l7hVar;
        this.g = bjgVar;
        this.h = isVar;
        wne wneVar = sjeVar.a;
        boolean z2 = false;
        if (wneVar != null) {
            z = false;
            z2 = true;
        } else {
            z = true;
        }
        String str = ia0.b.a;
        deb debVar = deb.v;
        jf0 jf0Var = new jf0(null, null, null, 31);
        dvf dvfVar = dvf.t;
        w21 w21Var = new w21("", dvfVar, dvfVar, false, false);
        a21 a21Var = new a21(null, null, null, false, 31);
        bz1 bz1Var = bz1.t;
        nz1 nz1Var = nz1.q;
        kb0 kb0Var = kb0.ENGLISH;
        n5g n5gVarA = o5g.a(new ome(z2, true, dvfVar, 0, bz1Var, nz1Var, kb0Var, kb0Var, str, dvfVar, debVar, false, false, false, f5h.q, false, true, false, false, false, true, null, null, null, null, null, null, jf0Var, false, true, false, null, null, false, kz1.q, z, true, dvfVar, debVar, null, w21Var, a21Var, i4.u, false, dvfVar, false));
        this.i = n5gVarA;
        this.j = rn3.s(n5gVarA);
        this.k = new ef8("ShareCardVM");
        this.l = wneVar != null ? tje.t : tje.u;
        this.m = wneVar != null ? wneVar.a : null;
        this.q = new mje(null, null, null, null, null, null, null, null, 255);
        i53.A(e9e.r(this), null, null, new pme(this, null), 3);
    }

    public static edh m(edh edhVar, lje ljeVar, boolean z) {
        String str;
        if (ljeVar == null) {
            return edhVar;
        }
        String str2 = ljeVar.a;
        if (!z || edhVar.m || (str = ljeVar.b) == null) {
            str = edhVar.l;
        }
        return edh.a(edhVar, null, false, false, null, null, str, str2, 6143);
    }

    public final void e() {
        n5g n5gVar;
        Object value;
        p4g p4gVar = this.x;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, ome.b((ome) value, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, new a21(null, null, null, false, 31), null, false, null, false, -1, 15871)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(zne zneVar, la3 la3Var) {
        rme rmeVar;
        if (la3Var instanceof rme) {
            rmeVar = (rme) la3Var;
            int i = rmeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rmeVar.x = i - Integer.MIN_VALUE;
            } else {
                rmeVar = new rme(this, la3Var);
            }
        } else {
            rmeVar = new rme(this, la3Var);
        }
        Object objW = rmeVar.v;
        int i2 = rmeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objW);
            sme smeVar = new sme(this, zneVar, ja3Var, (byte) 0);
            rmeVar.x = 1;
            objW = bv3.W(6000L, smeVar, rmeVar);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objW);
        }
        List list = (List) objW;
        return list == null ? mp4.q : list;
    }

    public final void g() {
        zne zneVar;
        Object value;
        wne wneVar = this.b.a;
        if (wneVar == null || (zneVar = wneVar.b) == null) {
            return;
        }
        n5g n5gVar = this.i;
        kb0 kb0Var = ((ome) n5gVar.getValue()).g;
        if (this.v != kb0Var) {
            Integer num = zneVar.e;
            if (num == null) {
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, ome.b((ome) value, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, new jf0(null, null, null, 15), false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -134217729, 16383)));
                return;
            }
            int iIntValue = num.intValue();
            this.v = kb0Var;
            p4g p4gVar = this.u;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.u = i53.A(e9e.r(this), null, null, new ps3((Object) this, iIntValue, (Object) zneVar, (Object) kb0Var, (ja3) null, (byte) 9), 3);
        }
    }

    public final void h(j31 j31Var) {
        n5g n5gVar;
        Object value;
        p4g p4gVar = this.x;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, ome.b((ome) value, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, new a21(j31Var, null, null, false, 22), null, false, null, false, -1, 15871)));
        this.x = i53.A(e9e.r(this), null, null, new sbe((byte) 6, ja3Var, (Object) this, (Object) j31Var), 3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:115:0x0215  */
    /* JADX WARN: Code duplicated, block: B:116:0x0217  */
    /* JADX WARN: Code duplicated, block: B:120:0x0221  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:164:0x02af  */
    /* JADX WARN: Code duplicated, block: B:165:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c0 A[PHI: r48 r49
      0x02c0: PHI (r48v5 bz1) = (r48v2 bz1), (r48v6 bz1) binds: [B:184:0x030d, B:167:0x02be] A[DONT_GENERATE, DONT_INLINE]
      0x02c0: PHI (r49v8 nz1) = (r49v3 nz1), (r49v9 nz1) binds: [B:184:0x030d, B:167:0x02be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:169:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:171:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:175:0x02da  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:181:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:182:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:183:0x0307  */
    /* JADX WARN: Code duplicated, block: B:186:0x0310  */
    /* JADX WARN: Code duplicated, block: B:188:0x0318  */
    /* JADX WARN: Code duplicated, block: B:189:0x0331  */
    /* JADX WARN: Code duplicated, block: B:191:0x0335  */
    /* JADX WARN: Code duplicated, block: B:193:0x033f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0345  */
    /* JADX WARN: Code duplicated, block: B:197:0x0349  */
    /* JADX WARN: Code duplicated, block: B:198:0x0360  */
    /* JADX WARN: Code duplicated, block: B:201:0x0376 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x0378  */
    /* JADX WARN: Code duplicated, block: B:203:0x037b  */
    /* JADX WARN: Code duplicated, block: B:205:0x037f  */
    /* JADX WARN: Code duplicated, block: B:207:0x038c  */
    /* JADX WARN: Code duplicated, block: B:209:0x038f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0392  */
    /* JADX WARN: Code duplicated, block: B:214:0x0399  */
    /* JADX WARN: Code duplicated, block: B:215:0x039c  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:220:0x03be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:223:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:225:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:226:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:227:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:230:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:232:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:236:0x0409 A[LOOP:2: B:234:0x0403->B:236:0x0409, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:238:0x0422  */
    /* JADX WARN: Code duplicated, block: B:240:0x0428  */
    /* JADX WARN: Code duplicated, block: B:242:0x042b  */
    /* JADX WARN: Code duplicated, block: B:244:0x042e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0434  */
    /* JADX WARN: Code duplicated, block: B:248:0x0437  */
    /* JADX WARN: Code duplicated, block: B:250:0x043e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0442 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x0444  */
    /* JADX WARN: Code duplicated, block: B:254:0x0447  */
    /* JADX WARN: Code duplicated, block: B:256:0x044b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0455  */
    /* JADX WARN: Code duplicated, block: B:260:0x045d  */
    /* JADX WARN: Code duplicated, block: B:263:0x0463 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x0465  */
    /* JADX WARN: Code duplicated, block: B:265:0x046c  */
    /* JADX WARN: Code duplicated, block: B:268:0x0474  */
    /* JADX WARN: Code duplicated, block: B:269:0x0484  */
    /* JADX WARN: Code duplicated, block: B:273:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:274:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:276:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:278:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:282:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:284:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:286:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:328:0x0545 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0430 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:182:0x02f4, please report this as an issue */
    public final void i() {
        kcg kcgVar;
        String strC;
        edh edhVarA;
        n5g n5gVar;
        ArrayList arrayList;
        String str;
        edh edhVar;
        String str2;
        String str3;
        String str4;
        String strD;
        String string;
        boolean z;
        uy1 uy1Var;
        zdh zdhVar;
        bz1 bz1Var;
        nz1 nz1Var;
        int i;
        int i2;
        String str5;
        String strE;
        ydh ydhVar;
        Integer num;
        int iIntValue;
        Integer num2;
        String strE2;
        Double d;
        String strValueOf;
        List list;
        ArrayList arrayList2;
        Iterator it;
        Integer numValueOf;
        String strE3;
        String str6;
        String str7;
        String strY;
        String str8;
        String str9;
        String str10;
        ea8 ea8Var;
        String str11;
        int iOrdinal;
        int i3;
        double dDoubleValue;
        ea8 ea8Var2;
        int iOrdinal2;
        gz1 gz1Var;
        Integer num3;
        char c;
        int i4;
        int i5;
        int i6;
        tme tmeVar = this;
        n5g n5gVar2 = tmeVar.i;
        ome omeVar = (ome) n5gVar2.getValue();
        kb0 kb0Var = omeVar.g;
        String str12 = omeVar.i;
        f5h f5hVar = omeVar.o;
        nz1 nz1Var2 = omeVar.f;
        bz1 bz1Var2 = omeVar.e;
        k3b k3bVar = tmeVar.r;
        byte b = 6;
        if (k3bVar == null) {
            is isVar = tmeVar.h;
            isVar.getClass();
            Locale localeForLanguageTag = Locale.forLanguageTag(kb0Var.t);
            Context context = isVar.a;
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(localeForLanguageTag);
            configuration.setLocales(new LocaleList(localeForLanguageTag));
            Resources resources = context.createConfigurationContext(configuration).getResources();
            resources.getClass();
            kcg kcgVar2 = new kcg(new vmb(resources, b), new ztk(cz1.Q(kb0Var)));
            tmeVar.r = new k3b(kb0Var, kcgVar2);
            kcgVar = kcgVar2;
        } else {
            if (k3bVar.q != kb0Var) {
                k3bVar = null;
            }
            if (k3bVar == null || (kcgVar = (kcg) k3bVar.t) == null) {
                is isVar2 = tmeVar.h;
                isVar2.getClass();
                Locale localeForLanguageTag2 = Locale.forLanguageTag(kb0Var.t);
                Context context2 = isVar2.a;
                Configuration configuration2 = new Configuration(context2.getResources().getConfiguration());
                configuration2.setLocale(localeForLanguageTag2);
                configuration2.setLocales(new LocaleList(localeForLanguageTag2));
                Resources resources2 = context2.createConfigurationContext(configuration2).getResources();
                resources2.getClass();
                kcg kcgVar3 = new kcg(new vmb(resources2, b), new ztk(cz1.Q(kb0Var)));
                tmeVar.r = new k3b(kb0Var, kcgVar3);
                kcgVar = kcgVar3;
            }
        }
        vke vkeVarC = omeVar.c();
        if (vkeVarC == null || (strC = vkeVarC.c()) == null) {
            strC = tmeVar.p;
        }
        edh edhVar2 = tmeVar.m;
        if (edhVar2 != null) {
            String str13 = omeVar.v;
            if (str13 == null) {
                str13 = edhVar2.k;
            }
            String str14 = str13;
            String str15 = omeVar.w;
            if (str15 == null) {
                str15 = edhVar2.l;
            }
            String str16 = str15;
            String str17 = omeVar.x;
            if (str17 == null) {
                str17 = edhVar2.n;
            }
            edhVarA = edh.a(edhVar2, null, false, false, null, str14, str16, str17, 5119);
        } else {
            edhVarA = null;
        }
        List list2 = mp4.q;
        if (edhVarA != null) {
            boolean z2 = omeVar.u;
            boolean z3 = omeVar.q;
            boolean z4 = omeVar.r;
            boolean z5 = omeVar.s;
            boolean z6 = omeVar.D;
            n5gVar = n5gVar2;
            uy1 uy1VarA = omeVar.a();
            String str18 = str12;
            boolean z7 = omeVar.T;
            boolean z8 = omeVar.J;
            String str19 = omeVar.G;
            ArrayList arrayListB = ldh.b(edhVarA, f5hVar, bz1Var2);
            boolean z9 = z8;
            boolean z10 = z5;
            String str20 = strC;
            ArrayList arrayList3 = new ArrayList(rl2.t0(arrayListB, 10));
            int size = arrayListB.size();
            int i7 = 0;
            while (i7 < size) {
                int i8 = i7 + 1;
                hdh hdhVar = (hdh) arrayListB.get(i7);
                Map map = ldh.a;
                hdhVar.getClass();
                ArrayList arrayList4 = arrayListB;
                zme zmeVar = tmeVar.o;
                ea8 ea8Var3 = edhVarA.c;
                ztk ztkVar = kcgVar.b;
                ArrayList arrayList5 = arrayList3;
                ULocale uLocale = (ULocale) ztkVar.t;
                f5h f5hVar2 = f5h.t;
                int i9 = size;
                uk1 uk1Var = uk1.q;
                uk1 uk1Var2 = f5hVar == f5hVar2 ? uk1.t : uk1Var;
                boolean z11 = z4;
                int iOrdinal3 = f5hVar.ordinal();
                boolean z12 = z6;
                boolean z13 = z3;
                if (iOrdinal3 != 0) {
                    if (iOrdinal3 == 1) {
                        String str21 = edhVarA.i;
                        if (str21 == null || (strD = xcg.y1(str21).toString()) == null || strD.length() <= 0) {
                        }
                    } else if (iOrdinal3 != 2) {
                        qp3.c();
                        return;
                    }
                    strD = null;
                } else {
                    strD = ldh.d(edhVarA);
                    if (strD == null) {
                        strD = null;
                    } else if (str19 != null && (string = xcg.y1(str19).toString()) != null) {
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string != null) {
                            strD = xcg.x1(280, string);
                        }
                    }
                }
                Integer num4 = (Integer) ldh.a.get(bz1Var2);
                idh idhVar = idh.t;
                if (num4 != null) {
                    int iIntValue2 = num4.intValue();
                    z = z2;
                    if (strD != null) {
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < strD.length()) {
                            char cCharAt = strD.charAt(i10);
                            if (Character.isHighSurrogate(cCharAt)) {
                                c = cCharAt;
                                int i12 = i10 + 1;
                                i4 = i10;
                                if (i12 < strD.length()) {
                                    char cCharAt2 = strD.charAt(i12);
                                    if (Character.isLowSurrogate(cCharAt2)) {
                                        i5 = (cCharAt2 - 56320) + ((c - 55296) << 10) + 65536;
                                    }
                                }
                                i11 += ((4352 <= i5 || i5 >= 4448) && (11904 > i5 || i5 >= 42192) && ((44032 > i5 || i5 >= 55204) && ((63744 > i5 || i5 >= 64256) && ((65072 > i5 || i5 >= 65104) && ((65280 > i5 || i5 >= 65377) && ((65504 > i5 || i5 >= 65511) && (131072 > i5 || i5 >= 262142))))))) ? 1 : 2;
                                if (i5 > 65535) {
                                    i6 = 2;
                                } else {
                                    i6 = 1;
                                }
                                i10 = i4 + i6;
                            } else {
                                c = cCharAt;
                                i4 = i10;
                            }
                            i5 = c;
                            i11 += ((4352 <= i5 || i5 >= 4448) && (11904 > i5 || i5 >= 42192) && ((44032 > i5 || i5 >= 55204) && ((63744 > i5 || i5 >= 64256) && ((65072 > i5 || i5 >= 65104) && ((65280 > i5 || i5 >= 65377) && ((65504 > i5 || i5 >= 65511) && (131072 > i5 || i5 >= 262142))))))) ? 1 : 2;
                            if (i5 > 65535) {
                                i6 = 2;
                            } else {
                                i6 = 1;
                            }
                            i10 = i4 + i6;
                        }
                        if (i11 <= iIntValue2) {
                            idhVar = idh.q;
                        }
                    } else {
                        idhVar = idh.q;
                    }
                } else {
                    z = z2;
                }
                idh idhVar2 = idhVar;
                if (!ldh.b(edhVarA, f5hVar, bz1Var2).contains(hdhVar) || (hdhVar == hdh.w && strD == null)) {
                    hdhVar = null;
                }
                if (hdhVar == null) {
                    hdhVar = hdh.q;
                }
                hdh hdhVar2 = hdhVar;
                zme zmeVar2 = (zmeVar == null || !z9) ? null : zmeVar;
                Set set = ldh.b;
                boolean z14 = set.contains(hdhVar2) || (z && !set.contains(hdhVar2));
                String strQ = cz1.Q(kb0Var);
                f5h f5hVar3 = f5hVar;
                boolean z15 = z9;
                String str22 = strD;
                boolean z16 = kb0Var == kb0.ARABIC;
                nz1 nz1Var3 = nz1.q;
                boolean z17 = z16;
                long j = uy1VarA != null ? nz1Var2 == nz1Var3 ? uy1VarA.a : uy1VarA.b : nz1Var2 == nz1Var3 ? 4287507515L : 4292897146L;
                if (uy1VarA != null) {
                    uy1Var = uy1VarA;
                    boolean z18 = uy1VarA.c;
                    String str23 = edhVarA.b;
                    zdhVar = edhVarA.a;
                    zdhVar.getClass();
                    if (zdhVar instanceof sdh) {
                        num3 = ((sdh) zdhVar).a;
                        if (num3 != null) {
                            strE = String.valueOf(num3.intValue());
                        } else {
                            strE = null;
                        }
                        bz1Var = bz1Var2;
                        nz1Var = nz1Var2;
                        if (strE == null) {
                            strE = "";
                        }
                    } else if (zdhVar instanceof ydh) {
                        ydhVar = (ydh) zdhVar;
                        num = ydhVar.a;
                        if (num != null) {
                            iIntValue = num.intValue();
                            bz1Var = bz1Var2;
                            num2 = ydhVar.b;
                            if (!ydhVar.c) {
                                num2 = null;
                            }
                            if (num2 == null) {
                                strE = bjb.j(iIntValue, "–");
                                nz1Var = nz1Var2;
                            } else {
                                nz1Var = nz1Var2;
                                if (num2.intValue() == iIntValue) {
                                    strE = String.valueOf(iIntValue);
                                } else {
                                    strE = iIntValue + "–" + num2;
                                }
                            }
                        } else {
                            bz1Var = bz1Var2;
                            nz1Var = nz1Var2;
                            strE = null;
                        }
                        if (strE == null) {
                            strE = "";
                        }
                    } else {
                        bz1Var = bz1Var2;
                        nz1Var = nz1Var2;
                        if (zdhVar instanceof vdh) {
                            vdh vdhVar = (vdh) zdhVar;
                            int i13 = vdhVar.b;
                            strE = kcgVar.c(gz1.f0, i13, kcgVar.b(vdhVar.a), kcgVar.b(i13));
                        } else {
                            if (zdhVar instanceof pdh) {
                                qp3.c();
                                return;
                            }
                            pdh pdhVar = (pdh) zdhVar;
                            i = pdhVar.b;
                            i2 = pdhVar.a;
                            str5 = pdhVar.c;
                            if (str5 == null) {
                                strE = kcgVar.e(gz1.t, kcgVar.b(i2), kcgVar.b(i));
                            } else {
                                if (xcg.X0(str5)) {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    strE = kcgVar.e(gz1.q, kcgVar.b(i2), kcgVar.b(i), ry1.D(str5));
                                } else {
                                    strE = kcgVar.e(gz1.t, kcgVar.b(i2), kcgVar.b(i));
                                }
                            }
                        }
                    }
                    if (ea8Var3 == null) {
                        strE2 = null;
                    } else {
                        if (z12) {
                            ea8Var2 = ea8Var3;
                        } else {
                            ea8Var2 = null;
                        }
                        if (ea8Var2 != null) {
                            q3j q3jVar = edhVarA.d;
                            q3jVar.getClass();
                            iOrdinal2 = q3jVar.ordinal();
                            if (iOrdinal2 != 0) {
                                gz1Var = gz1.u;
                            } else if (iOrdinal2 != 1) {
                                gz1Var = gz1.v;
                            } else {
                                if (iOrdinal2 == 2) {
                                    qp3.c();
                                    return;
                                }
                                gz1Var = gz1.w;
                            }
                            String bestPattern = DateTimePatternGenerator.getInstance(uLocale).getBestPattern("yMMMd");
                            bestPattern.getClass();
                            strE2 = kcgVar.e(gz1Var, ztkVar.y(ea8Var2, bestPattern));
                        } else {
                            strE2 = null;
                        }
                    }
                    d = edhVarA.e;
                    if (d == null) {
                        strValueOf = null;
                    } else {
                        if (!z13) {
                            d = null;
                        }
                        if (d != null) {
                            dDoubleValue = d.doubleValue();
                            if (dDoubleValue % 1.0d == 0.0d) {
                                strValueOf = kcgVar.b((int) dDoubleValue);
                            } else {
                                strValueOf = String.valueOf(dDoubleValue);
                            }
                        } else {
                            strValueOf = null;
                        }
                    }
                    list = edhVarA.j;
                    if (!z11) {
                        list = null;
                    }
                    if (list == null) {
                        list = list2;
                    }
                    String str24 = strE2;
                    String str25 = strValueOf;
                    kb0 kb0Var2 = kb0Var;
                    arrayList2 = new ArrayList(rl2.t0(ql2.q1(list, 4), 10));
                    for (it = r1.iterator(); it.hasNext(); it = it) {
                        one oneVar = (one) it.next();
                        arrayList2.add(new nke(oneVar.a, oneVar.b));
                    }
                    if (str22 != null) {
                        iOrdinal = bz1Var.ordinal();
                        if (iOrdinal != 0) {
                            i3 = 10;
                        } else if (iOrdinal != 1) {
                            i3 = 9;
                        } else {
                            if (iOrdinal == 2) {
                                qp3.c();
                                return;
                            }
                            i3 = 6;
                        }
                        numValueOf = Integer.valueOf(i3);
                    } else {
                        numValueOf = null;
                    }
                    if (str22 == null) {
                        strE3 = null;
                    } else {
                        if (uk1Var2 == uk1Var) {
                            str11 = str22;
                        } else {
                            str11 = null;
                        }
                        if (str11 != null) {
                            strE3 = kcgVar.e(gz1.x, new String[0]);
                        } else {
                            strE3 = null;
                        }
                    }
                    String str26 = edhVarA.k;
                    str6 = edhVarA.l;
                    if (!z14) {
                        str6 = null;
                    }
                    String str27 = edhVarA.n;
                    if (ea8Var3 != null) {
                        if (z12) {
                            ea8Var = ea8Var3;
                        } else {
                            ea8Var = null;
                        }
                        str7 = strE3;
                        if (ea8Var != null) {
                            String bestPattern2 = DateTimePatternGenerator.getInstance(uLocale).getBestPattern("yMMMd");
                            bestPattern2.getClass();
                            strY = ztkVar.y(ea8Var, bestPattern2);
                        }
                        String str28 = strY;
                        qke qkeVar = new qke(kcgVar.e(gz1.N, new String[0]), kcgVar.e(gz1.O, new String[0]), kcgVar.e(gz1.P, new String[0]));
                        if (zmeVar2 != null) {
                            str8 = zmeVar2.a;
                        } else {
                            str8 = null;
                        }
                        String str29 = str8 != null ? str8 : "";
                        if (zmeVar2 != null || (str9 = zmeVar2.b) == null || xcg.f1(str9, "@").equalsIgnoreCase(zmeVar2.a)) {
                            str9 = null;
                        }
                        if (zmeVar2 != null) {
                            str10 = zmeVar2.c;
                        } else {
                            str10 = null;
                        }
                        boolean z19 = z;
                        boolean z20 = z10;
                        String str30 = str18;
                        nz1 nz1Var4 = nz1Var;
                        String str31 = str6;
                        bz1 bz1Var3 = bz1Var;
                        arrayList5.add(new rke(bz1Var3, nz1Var4, strQ, z17, str30, hdhVar2, idhVar2, str23, strE, str24, str25, z20, str22, uk1Var2, arrayList2, numValueOf, str7, str26, str31, str27, str28, qkeVar, str29, str9, str10, j, z18, z7));
                        arrayList3 = arrayList5;
                        z2 = z19;
                        str20 = str20;
                        edhVarA = edhVarA;
                        z3 = z13;
                        z4 = z11;
                        bz1Var2 = bz1Var3;
                        nz1Var2 = nz1Var4;
                        z10 = z20;
                        i7 = i8;
                        arrayListB = arrayList4;
                        f5hVar = f5hVar3;
                        uy1VarA = uy1Var;
                        z9 = z15;
                        size = i9;
                        kb0Var = kb0Var2;
                        tmeVar = this;
                        str18 = str30;
                        z6 = z12;
                    } else {
                        numValueOf = numValueOf;
                        str7 = strE3;
                    }
                    strY = null;
                    String str210 = strY;
                    qke qkeVar2 = new qke(kcgVar.e(gz1.N, new String[0]), kcgVar.e(gz1.O, new String[0]), kcgVar.e(gz1.P, new String[0]));
                    if (zmeVar2 != null) {
                        str8 = zmeVar2.a;
                    } else {
                        str8 = null;
                    }
                    if (str8 != null) {
                    }
                    if (zmeVar2 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    if (zmeVar2 != null) {
                        str10 = zmeVar2.c;
                    } else {
                        str10 = null;
                    }
                    boolean z110 = z;
                    boolean z21 = z10;
                    String str32 = str18;
                    nz1 nz1Var5 = nz1Var;
                    String str33 = str6;
                    bz1 bz1Var4 = bz1Var;
                    arrayList5.add(new rke(bz1Var4, nz1Var5, strQ, z17, str32, hdhVar2, idhVar2, str23, strE, str24, str25, z21, str22, uk1Var2, arrayList2, numValueOf, str7, str26, str33, str27, str210, qkeVar2, str29, str9, str10, j, z18, z7));
                    arrayList3 = arrayList5;
                    z2 = z110;
                    str20 = str20;
                    edhVarA = edhVarA;
                    z3 = z13;
                    z4 = z11;
                    bz1Var2 = bz1Var4;
                    nz1Var2 = nz1Var5;
                    z10 = z21;
                    i7 = i8;
                    arrayListB = arrayList4;
                    f5hVar = f5hVar3;
                    uy1VarA = uy1Var;
                    z9 = z15;
                    size = i9;
                    kb0Var = kb0Var2;
                    tmeVar = this;
                    str18 = str32;
                    z6 = z12;
                } else {
                    uy1Var = uy1VarA;
                }
                String str211 = edhVarA.b;
                zdhVar = edhVarA.a;
                zdhVar.getClass();
                if (zdhVar instanceof sdh) {
                    num3 = ((sdh) zdhVar).a;
                    if (num3 != null) {
                        strE = String.valueOf(num3.intValue());
                    } else {
                        strE = null;
                    }
                    bz1Var = bz1Var2;
                    nz1Var = nz1Var2;
                    if (strE == null) {
                        strE = "";
                    }
                } else if (zdhVar instanceof ydh) {
                    ydhVar = (ydh) zdhVar;
                    num = ydhVar.a;
                    if (num != null) {
                        iIntValue = num.intValue();
                        bz1Var = bz1Var2;
                        num2 = ydhVar.b;
                        if (!ydhVar.c) {
                            num2 = null;
                        }
                        if (num2 == null) {
                            strE = bjb.j(iIntValue, "–");
                            nz1Var = nz1Var2;
                        } else {
                            nz1Var = nz1Var2;
                            if (num2.intValue() == iIntValue) {
                                strE = String.valueOf(iIntValue);
                            } else {
                                strE = iIntValue + "–" + num2;
                            }
                        }
                    } else {
                        bz1Var = bz1Var2;
                        nz1Var = nz1Var2;
                        strE = null;
                    }
                    if (strE == null) {
                        strE = "";
                    }
                } else {
                    bz1Var = bz1Var2;
                    nz1Var = nz1Var2;
                    if (zdhVar instanceof vdh) {
                        vdh vdhVar2 = (vdh) zdhVar;
                        int i14 = vdhVar2.b;
                        strE = kcgVar.c(gz1.f0, i14, kcgVar.b(vdhVar2.a), kcgVar.b(i14));
                    } else {
                        if (zdhVar instanceof pdh) {
                            qp3.c();
                            return;
                        }
                        pdh pdhVar2 = (pdh) zdhVar;
                        i = pdhVar2.b;
                        i2 = pdhVar2.a;
                        str5 = pdhVar2.c;
                        if (str5 == null) {
                            strE = kcgVar.e(gz1.t, kcgVar.b(i2), kcgVar.b(i));
                        } else {
                            if (xcg.X0(str5)) {
                                str5 = null;
                            }
                            if (str5 != null) {
                                strE = kcgVar.e(gz1.q, kcgVar.b(i2), kcgVar.b(i), ry1.D(str5));
                            } else {
                                strE = kcgVar.e(gz1.t, kcgVar.b(i2), kcgVar.b(i));
                            }
                        }
                    }
                }
                if (ea8Var3 == null) {
                    strE2 = null;
                } else {
                    if (z12) {
                        ea8Var2 = ea8Var3;
                    } else {
                        ea8Var2 = null;
                    }
                    if (ea8Var2 != null) {
                        q3j q3jVar2 = edhVarA.d;
                        q3jVar2.getClass();
                        iOrdinal2 = q3jVar2.ordinal();
                        if (iOrdinal2 != 0) {
                            gz1Var = gz1.u;
                        } else if (iOrdinal2 != 1) {
                            gz1Var = gz1.v;
                        } else {
                            if (iOrdinal2 == 2) {
                                qp3.c();
                                return;
                            }
                            gz1Var = gz1.w;
                        }
                        String bestPattern3 = DateTimePatternGenerator.getInstance(uLocale).getBestPattern("yMMMd");
                        bestPattern3.getClass();
                        strE2 = kcgVar.e(gz1Var, ztkVar.y(ea8Var2, bestPattern3));
                    } else {
                        strE2 = null;
                    }
                }
                d = edhVarA.e;
                if (d == null) {
                    strValueOf = null;
                } else {
                    if (!z13) {
                        d = null;
                    }
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                        if (dDoubleValue % 1.0d == 0.0d) {
                            strValueOf = kcgVar.b((int) dDoubleValue);
                        } else {
                            strValueOf = String.valueOf(dDoubleValue);
                        }
                    } else {
                        strValueOf = null;
                    }
                }
                list = edhVarA.j;
                if (!z11) {
                    list = null;
                }
                if (list == null) {
                    list = list2;
                }
                String str212 = strE2;
                String str213 = strValueOf;
                kb0 kb0Var3 = kb0Var;
                arrayList2 = new ArrayList(rl2.t0(ql2.q1(list, 4), 10));
                while (it.hasNext()) {
                    one oneVar2 = (one) it.next();
                    arrayList2.add(new nke(oneVar2.a, oneVar2.b));
                }
                if (str22 != null) {
                    iOrdinal = bz1Var.ordinal();
                    if (iOrdinal != 0) {
                        i3 = 10;
                    } else if (iOrdinal != 1) {
                        i3 = 9;
                    } else {
                        if (iOrdinal == 2) {
                            qp3.c();
                            return;
                        }
                        i3 = 6;
                    }
                    numValueOf = Integer.valueOf(i3);
                } else {
                    numValueOf = null;
                }
                if (str22 == null) {
                    strE3 = null;
                } else {
                    if (uk1Var2 == uk1Var) {
                        str11 = str22;
                    } else {
                        str11 = null;
                    }
                    if (str11 != null) {
                        strE3 = kcgVar.e(gz1.x, new String[0]);
                    } else {
                        strE3 = null;
                    }
                }
                String str214 = edhVarA.k;
                str6 = edhVarA.l;
                if (!z14) {
                    str6 = null;
                }
                String str215 = edhVarA.n;
                if (ea8Var3 != null) {
                    if (z12) {
                        ea8Var = ea8Var3;
                    } else {
                        ea8Var = null;
                    }
                    str7 = strE3;
                    if (ea8Var != null) {
                        String bestPattern4 = DateTimePatternGenerator.getInstance(uLocale).getBestPattern("yMMMd");
                        bestPattern4.getClass();
                        strY = ztkVar.y(ea8Var, bestPattern4);
                    }
                    String str216 = strY;
                    qke qkeVar3 = new qke(kcgVar.e(gz1.N, new String[0]), kcgVar.e(gz1.O, new String[0]), kcgVar.e(gz1.P, new String[0]));
                    if (zmeVar2 != null) {
                        str8 = zmeVar2.a;
                    } else {
                        str8 = null;
                    }
                    if (str8 != null) {
                    }
                    if (zmeVar2 != null) {
                        str9 = null;
                    } else {
                        str9 = null;
                    }
                    if (zmeVar2 != null) {
                        str10 = zmeVar2.c;
                    } else {
                        str10 = null;
                    }
                    boolean z111 = z;
                    boolean z22 = z10;
                    String str34 = str18;
                    nz1 nz1Var6 = nz1Var;
                    String str35 = str6;
                    bz1 bz1Var5 = bz1Var;
                    arrayList5.add(new rke(bz1Var5, nz1Var6, strQ, z17, str34, hdhVar2, idhVar2, str211, strE, str212, str213, z22, str22, uk1Var2, arrayList2, numValueOf, str7, str214, str35, str215, str216, qkeVar3, str29, str9, str10, j, z18, z7));
                    arrayList3 = arrayList5;
                    z2 = z111;
                    str20 = str20;
                    edhVarA = edhVarA;
                    z3 = z13;
                    z4 = z11;
                    bz1Var2 = bz1Var5;
                    nz1Var2 = nz1Var6;
                    z10 = z22;
                    i7 = i8;
                    arrayListB = arrayList4;
                    f5hVar = f5hVar3;
                    uy1VarA = uy1Var;
                    z9 = z15;
                    size = i9;
                    kb0Var = kb0Var3;
                    tmeVar = this;
                    str18 = str34;
                    z6 = z12;
                } else {
                    numValueOf = numValueOf;
                    str7 = strE3;
                }
                strY = null;
                String str217 = strY;
                qke qkeVar4 = new qke(kcgVar.e(gz1.N, new String[0]), kcgVar.e(gz1.O, new String[0]), kcgVar.e(gz1.P, new String[0]));
                if (zmeVar2 != null) {
                    str8 = zmeVar2.a;
                } else {
                    str8 = null;
                }
                if (str8 != null) {
                }
                if (zmeVar2 != null) {
                    str9 = null;
                } else {
                    str9 = null;
                }
                if (zmeVar2 != null) {
                    str10 = zmeVar2.c;
                } else {
                    str10 = null;
                }
                boolean z112 = z;
                boolean z23 = z10;
                String str36 = str18;
                nz1 nz1Var7 = nz1Var;
                String str37 = str6;
                bz1 bz1Var6 = bz1Var;
                arrayList5.add(new rke(bz1Var6, nz1Var7, strQ, z17, str36, hdhVar2, idhVar2, str211, strE, str212, str213, z23, str22, uk1Var2, arrayList2, numValueOf, str7, str214, str37, str215, str217, qkeVar4, str29, str9, str10, j, z18, z7));
                arrayList3 = arrayList5;
                z2 = z112;
                str20 = str20;
                edhVarA = edhVarA;
                z3 = z13;
                z4 = z11;
                bz1Var2 = bz1Var6;
                nz1Var2 = nz1Var7;
                z10 = z23;
                i7 = i8;
                arrayListB = arrayList4;
                f5hVar = f5hVar3;
                uy1VarA = uy1Var;
                z9 = z15;
                size = i9;
                kb0Var = kb0Var3;
                tmeVar = this;
                str18 = str36;
                z6 = z12;
            }
            list2 = arrayList3;
            edhVar = edhVarA;
            str = str20;
        } else {
            n5gVar = n5gVar2;
            bz1 bz1Var7 = bz1Var2;
            String str38 = strC;
            edh edhVar3 = edhVarA;
            rub rubVar = tmeVar.n;
            if (rubVar != null) {
                uy1 uy1VarA2 = omeVar.a();
                boolean z24 = omeVar.T;
                boolean z25 = omeVar.J;
                boolean z26 = omeVar.K;
                String str39 = str12;
                deb debVar = omeVar.M;
                String str40 = omeVar.N;
                debVar.getClass();
                ArrayList arrayListO = g.o(rubVar, bz1Var7);
                arrayList = new ArrayList(rl2.t0(arrayListO, 10));
                int size2 = arrayListO.size();
                int i15 = 0;
                while (i15 < size2) {
                    int i16 = i15 + 1;
                    tub tubVar = (tub) arrayListO.get(i15);
                    tubVar.getClass();
                    String str41 = str38;
                    ArrayList arrayList6 = arrayListO;
                    kcg kcgVar4 = kcgVar;
                    int i17 = size2;
                    edh edhVar4 = edhVar3;
                    ArrayList arrayList7 = arrayList;
                    bz1 bz1Var8 = bz1Var7;
                    String str42 = str39;
                    uy1 uy1Var2 = uy1VarA2;
                    sub subVar = new sub(tubVar, bz1Var8, nz1Var2, kb0Var, str42, uy1Var2, z24, z25, z26, debVar, str40);
                    bz1Var7 = bz1Var8;
                    arrayList7.add(g.i(rubVar, subVar, kcgVar4));
                    arrayList = arrayList7;
                    uy1VarA2 = uy1Var2;
                    str39 = str42;
                    i15 = i16;
                    size2 = i17;
                    edhVar3 = edhVar4;
                    str38 = str41;
                    debVar = debVar;
                    kcgVar = kcgVar4;
                    arrayListO = arrayList6;
                }
            } else {
                arrayList = null;
            }
            str = str38;
            edhVar = edhVar3;
            if (arrayList != null) {
                list2 = arrayList;
            }
        }
        Iterator it2 = list2.iterator();
        int i18 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i18 = -1;
                break;
            } else if (e77.i(((vke) it2.next()).c(), str)) {
                break;
            } else {
                i18++;
            }
        }
        int i19 = i18 < 0 ? 0 : i18;
        while (true) {
            Object value = n5gVar.getValue();
            ome omeVar2 = (ome) value;
            mx6 mx6VarH0 = ayc.h0(list2);
            edh edhVar5 = this.m;
            if (edhVar5 != null) {
                String str43 = edhVar5.k;
                String str44 = edhVar5.l;
                str4 = edhVar5.n;
                str2 = str43;
                str3 = str44;
            } else {
                str2 = null;
                str3 = null;
                str4 = null;
            }
            edh edhVar6 = edhVar;
            n5g n5gVar3 = n5gVar;
            if (n5gVar3.i(value, ome.b(omeVar2, false, mx6VarH0, i19, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, edhVar6 != null ? edhVar6.l != null : omeVar2.t, false, null, null, null, str2, str3, str4, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -117964813, 16383))) {
                return;
            }
            n5gVar = n5gVar3;
            edhVar = edhVar6;
        }
    }

    public final void j(String str) {
        Object value;
        ome omeVar;
        Object value2;
        ome omeVar2;
        str.getClass();
        p4g p4gVar = this.w;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        String string = xcg.y1(str).toString();
        int length = string.length();
        n5g n5gVar = this.i;
        if (length < 2) {
            do {
                value2 = n5gVar.getValue();
                omeVar2 = (ome) value2;
            } while (!n5gVar.i(value2, ome.b(omeVar2, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, w21.a(omeVar2.O, str, dvf.t, null, false, false, 4), null, null, false, null, false, -1, 16127)));
        } else {
            do {
                value = n5gVar.getValue();
                omeVar = (ome) value;
            } while (!n5gVar.i(value, ome.b(omeVar, false, null, 0, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, w21.a(omeVar.O, str, null, null, true, false, 6), null, null, false, null, false, -1, 16127)));
            this.w = i53.A(e9e.r(this), null, null, new sbe((byte) 8, ja3Var, (Object) this, (Object) string), 3);
        }
    }

    public final void k(int i) {
        n5g n5gVar = this.i;
        int i2 = i;
        vke vkeVar = (vke) ql2.N0(i2, ((ome) n5gVar.getValue()).c);
        if (vkeVar == null) {
            return;
        }
        while (true) {
            Object value = n5gVar.getValue();
            vke vkeVar2 = vkeVar;
            if (n5gVar.i(value, ome.b((ome) value, false, null, i2, null, null, null, null, null, null, null, false, false, false, null, false, false, false, false, false, false, null, null, null, null, null, null, null, false, false, false, null, null, false, null, false, false, null, null, null, null, null, null, false, null, false, -9, 16381))) {
                byte b = 7;
                i53.A(e9e.r(this), null, null, new sbe(b, (ja3) null, this, new mje(vkeVar2.c(), null, null, null, null, null, null, null, 254)), 3);
                return;
            }
            i2 = i;
            vkeVar = vkeVar2;
        }
    }

    public final void l(mje mjeVar, gt5 gt5Var) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.i;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, gt5Var.j(value)));
        if (mjeVar != null) {
            i53.A(e9e.r(this), null, null, new sbe((byte) 7, (ja3) null, (Object) this, (Object) mjeVar), 3);
        }
        i();
    }
}
