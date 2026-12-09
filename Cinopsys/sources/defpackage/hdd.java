package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class hdd {
    public static final List l = bn1.O("tip_coffee", "tip_popcorn", "tip_movie_ticket", "supporter_lifetime");
    public static final Set m = ual.a0("supporter_lifetime");
    public static final Map n = jk8.S(new k3b("tip_coffee", "☕"), new k3b("tip_popcorn", "🍿"), new k3b("tip_movie_ticket", "🎬"), new k3b("supporter_lifetime", "💎"));
    public final odd a;
    public final bjg b;
    public final h4d c;
    public final us6 d;
    public final hc3 e;
    public final ef8 f;
    public final n5g g;
    public final oyc h;
    public final n5g i;
    public final v4a j;
    public boolean k;

    public hdd(odd oddVar, bjg bjgVar, h4d h4dVar, us6 us6Var, hc3 hc3Var) {
        oddVar.getClass();
        bjgVar.getClass();
        h4dVar.getClass();
        us6Var.getClass();
        hc3Var.getClass();
        this.a = oddVar;
        this.b = bjgVar;
        this.c = h4dVar;
        this.d = us6Var;
        this.e = hc3Var;
        this.f = new ef8("RevenueCatBilling");
        n5g n5gVarA = o5g.a(mh1.a);
        this.g = n5gVarA;
        this.h = rn3.s(n5gVarA);
        tp4 tp4Var = tp4.q;
        mp4 mp4Var = mp4.q;
        this.i = o5g.a(new add(null, null, mp4Var, mp4Var, tp4Var, false));
        this.j = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, gt5 gt5Var, la3 la3Var) {
        bdd bddVar;
        if (la3Var instanceof bdd) {
            bddVar = (bdd) la3Var;
            int i = bddVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                bddVar.y = i - Integer.MIN_VALUE;
            } else {
                bddVar = new bdd(this, la3Var);
            }
        } else {
            bddVar = new bdd(this, la3Var);
        }
        Object obj = bddVar.w;
        int i2 = bddVar.y;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = bddVar.v;
                d26.N(obj);
                return obj;
            }
            d26.N(obj);
            bddVar.v = str;
            bddVar.y = 1;
            Object objJ = gt5Var.j(bddVar);
            Object obj2 = jc3.q;
            return objJ == obj2 ? obj2 : objJ;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.f.a, null, cg5.n("RevenueCat ", str, " failed: ", e2.getMessage()), false);
            return null;
        }
    }

    public final void b() {
        boolean zD = this.c.a.d("billing_tip_jar_enabled");
        ja3 ja3Var = null;
        n5g n5gVar = this.g;
        if (!zD) {
            n5gVar.n(null, new lh1("Billing is not available"));
            return;
        }
        Object value = n5gVar.getValue();
        jh1 jh1Var = jh1.a;
        if (e77.i(value, jh1Var)) {
            return;
        }
        if (!((add) this.i.getValue()).f) {
            n5gVar.n(null, jh1Var);
        }
        i53.A(this.e, null, null, new sec(this, ja3Var, (byte) 5), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(la3 la3Var) {
        cdd cddVar;
        Object value;
        add addVar;
        ArrayList arrayList;
        Object next;
        sch schVar;
        ArrayList arrayList2;
        if (la3Var instanceof cdd) {
            cddVar = (cdd) la3Var;
            int i = cddVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cddVar.x = i - Integer.MIN_VALUE;
            } else {
                cddVar = new cdd(this, la3Var);
            }
        } else {
            cddVar = new cdd(this, la3Var);
        }
        Object objA = cddVar.v;
        int i2 = cddVar.x;
        byte b = 0;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objA);
            gt5 dddVar = new ddd(this, ja3Var, b);
            cddVar.x = 1;
            objA = a("products", dddVar, cddVar);
            Object obj = jc3.q;
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA);
        }
        List list = (List) objA;
        woi woiVar = woi.a;
        n5g n5gVar = this.i;
        n5g n5gVar2 = this.g;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list) {
                if (((mag) obj2).d().length() > 0) {
                    arrayList3.add(obj2);
                } else {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
            int size = arrayList4.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList4.get(i3);
                i3++;
                mag magVar = (mag) obj3;
                String strB = magVar.b();
                String strC = magVar.c();
                String strA = magVar.a();
                long jE = magVar.e();
                String str = (String) n.get(magVar.b());
                if (str == null) {
                    str = "☕";
                }
                arrayList5.add(new sch(jE, strB, strC, strA, str));
            }
            List listN1 = ql2.n1(arrayList5, new fvc((byte) 6));
            do {
                value = n5gVar.getValue();
                addVar = (add) value;
                arrayList = new ArrayList();
                for (Object obj4 : listN1) {
                    if (!e77.i(((sch) obj4).a(), "supporter_lifetime")) {
                        arrayList.add(obj4);
                    }
                }
                Iterator it = listN1.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!e77.i(((sch) next).a(), "supporter_lifetime"));
                schVar = (sch) next;
                arrayList2 = new ArrayList(rl2.t0(arrayList3, 10));
                int size2 = arrayList3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj5 = arrayList3.get(i4);
                    i4++;
                    mag magVar2 = (mag) obj5;
                    arrayList2.add(new gfg(magVar2.e(), magVar2.b(), magVar2.c(), magVar2.a(), magVar2.d()));
                }
            } while (!n5gVar.i(value, add.a(addVar, arrayList, schVar, ql2.n1(arrayList2, new fvc((byte) 7)), null, null, 24)));
            if (!(n5gVar2.getValue() instanceof nh1)) {
                n5gVar2.n(null, d());
                return woiVar;
            }
        } else if (!((add) n5gVar.getValue()).f) {
            n5gVar2.n(null, list == null ? new lh1("Unable to load products") : kh1.a);
        }
        return woiVar;
    }

    public final oh1 d() {
        add addVar = (add) this.i.getValue();
        List list = addVar.a;
        List list2 = addVar.c;
        sch schVar = addVar.b;
        gfg gfgVar = addVar.e;
        Set set = addVar.d;
        return new oh1(gfgVar, schVar, list, list2, set, set.contains("supporter_lifetime"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, la3 la3Var) {
        edd eddVar;
        if (la3Var instanceof edd) {
            eddVar = (edd) la3Var;
            int i = eddVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                eddVar.y = i - Integer.MIN_VALUE;
            } else {
                eddVar = new edd(this, la3Var);
            }
        } else {
            eddVar = new edd(this, la3Var);
        }
        Object obj = eddVar.w;
        int i2 = eddVar.y;
        woi woiVar = woi.a;
        bjg bjgVar = this.b;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            eddVar.v = str;
            eddVar.y = 1;
            if (bjgVar.f(str, eddVar) != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = eddVar.v;
        d26.N(obj);
        if (this.c.e().d.contains(str)) {
            eddVar.v = null;
            eddVar.y = 2;
            if (bjgVar.g(eddVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a2 A[Catch: all -> 0x02d5, TRY_ENTER, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b7 A[Catch: all -> 0x02d5, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01da  */
    /* JADX WARN: Code duplicated, block: B:115:0x0200 A[Catch: all -> 0x03bb, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:117:0x020a A[Catch: all -> 0x03bb, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0213  */
    /* JADX WARN: Code duplicated, block: B:122:0x0228  */
    /* JADX WARN: Code duplicated, block: B:124:0x022b A[Catch: all -> 0x03bb, PHI: r5 r6 r8
      0x022b: PHI (r5v25 ??) = (r5v22 ??), (r5v27 ??) binds: [B:123:0x0229, B:37:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x022b: PHI (r6v20 em3) = (r6v17 em3), (r6v25 em3) binds: [B:123:0x0229, B:37:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x022b: PHI (r8v5 boolean) = (r8v3 boolean), (r8v7 boolean) binds: [B:123:0x0229, B:37:0x00a5] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:126:0x023b A[Catch: all -> 0x02d5, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0244 A[Catch: all -> 0x03bb, TRY_ENTER, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:131:0x024e A[Catch: all -> 0x02d5, TRY_ENTER, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x026e A[Catch: all -> 0x02d5, PHI: r0 r5 r8
      0x026e: PHI (r0v58 java.lang.Object) = (r0v57 java.lang.Object), (r0v1 java.lang.Object) binds: [B:134:0x026c, B:32:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x026e: PHI (r5v28 ??) = (r5v50 ??), (r5v31 ??) binds: [B:134:0x026c, B:32:0x0092] A[DONT_GENERATE, DONT_INLINE]
      0x026e: PHI (r8v8 boolean) = (r8v5 boolean), (r8v13 boolean) binds: [B:134:0x026c, B:32:0x0092] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0276 A[Catch: all -> 0x02d5, TRY_LEAVE, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0288  */
    /* JADX WARN: Code duplicated, block: B:141:0x0292 A[Catch: all -> 0x03bb, PHI: r5 r8
      0x0292: PHI (r5v32 ??) = (r5v25 ??), (r5v25 ??), (r5v28 ??), (r5v34 ??) binds: [B:217:0x0292, B:127:0x0242, B:136:0x0274, B:140:0x028d] A[DONT_GENERATE, DONT_INLINE]
      0x0292: PHI (r8v14 boolean) = (r8v5 boolean), (r8v5 boolean), (r8v8 boolean), (r8v16 boolean) binds: [B:217:0x0292, B:127:0x0242, B:136:0x0274, B:140:0x028d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:143:0x02a6 A[Catch: all -> 0x03bb, PHI: r0 r5 r8
      0x02a6: PHI (r0v65 java.lang.Object) = (r0v64 java.lang.Object), (r0v1 java.lang.Object) binds: [B:142:0x02a4, B:26:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x02a6: PHI (r5v36 ??) = (r5v49 ??), (r5v38 ??) binds: [B:142:0x02a4, B:26:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x02a6: PHI (r8v20 boolean) = (r8v14 boolean), (r8v24 boolean) binds: [B:142:0x02a4, B:26:0x0073] A[DONT_GENERATE, DONT_INLINE], TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02be  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d2 A[Catch: all -> 0x02d5, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x02d9 A[Catch: all -> 0x03bb, TRY_ENTER, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:155:0x02dd A[Catch: all -> 0x03bb, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02e9 A[Catch: all -> 0x03bb, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02fb A[Catch: all -> 0x03bb, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:162:0x030d A[LOOP:1: B:156:0x02e3->B:162:0x030d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:167:0x031a A[Catch: all -> 0x03bb, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0329  */
    /* JADX WARN: Code duplicated, block: B:170:0x032c  */
    /* JADX WARN: Code duplicated, block: B:172:0x033c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0340  */
    /* JADX WARN: Code duplicated, block: B:179:0x0365 A[Catch: all -> 0x03bb, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0395  */
    /* JADX WARN: Code duplicated, block: B:200:0x03b3 A[LOOP:0: B:147:0x02c9->B:200:0x03b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:213:0x035b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:? A[LOOP:2: B:129:0x0248->B:219:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x011a A[Catch: all -> 0x03bb, PHI: r0 r5
      0x011a: PHI (r0v13 java.lang.Object) = (r0v12 java.lang.Object), (r0v1 java.lang.Object) binds: [B:69:0x0118, B:62:0x00f4] A[DONT_GENERATE, DONT_INLINE]
      0x011a: PHI (r5v6 ??) = (r5v69 ??), (r5v70 ??) binds: [B:69:0x0118, B:62:0x00f4] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0122 A[Catch: all -> 0x02d5, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0131 A[Catch: all -> 0x03bb, PHI: r5
      0x0131: PHI (r5v8 ??) = (r5v66 ??), (r5v67 ??), (r5v68 ??) binds: [B:71:0x0120, B:73:0x012f, B:59:0x00ee] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0141 A[Catch: all -> 0x03bb, PHI: r0 r5
      0x0141: PHI (r0v20 java.lang.Object) = (r0v19 java.lang.Object), (r0v1 java.lang.Object) binds: [B:75:0x013f, B:56:0x00e8] A[DONT_GENERATE, DONT_INLINE]
      0x0141: PHI (r5v10 ??) = (r5v64 ??), (r5v65 ??) binds: [B:75:0x013f, B:56:0x00e8] A[DONT_GENERATE, DONT_INLINE], TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0145 A[Catch: all -> 0x03bb, TRY_LEAVE, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0149 A[Catch: all -> 0x02d5, TRY_ENTER, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0158  */
    /* JADX WARN: Code duplicated, block: B:85:0x0165 A[Catch: all -> 0x02d5, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0169 A[Catch: all -> 0x02d5, TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x017d A[Catch: all -> 0x02d5, PHI: r5
      0x017d: PHI (r5v16 ??) = (r5v59 ??), (r5v60 ??) binds: [B:88:0x017b, B:48:0x00cf] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {all -> 0x02d5, blocks: (B:149:0x02d2, B:135:0x026e, B:137:0x0276, B:126:0x023b, B:131:0x024e, B:133:0x025a, B:45:0x00c8, B:91:0x018f, B:100:0x01a2, B:102:0x01ac, B:107:0x01b7, B:48:0x00cf, B:89:0x017d, B:83:0x015d, B:85:0x0165, B:87:0x0169, B:56:0x00e8, B:80:0x0149, B:59:0x00ee, B:62:0x00f4, B:72:0x0122), top: B:206:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0194 A[PHI: r5
      0x0194: PHI (r5v19 ??) = (r5v54 ??), (r5v55 ??) binds: [B:77:0x0143, B:92:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x0197  */
    /* JADX WARN: Code duplicated, block: B:95:0x0198 A[PHI: r0 r5
      0x0198: PHI (r0v23 em3) = (r0v21 em3), (r0v27 em3) binds: [B:79:0x0147, B:94:0x0197] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r5v12 ??) = (r5v62 ??), (r5v63 ??) binds: [B:79:0x0147, B:94:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x019c A[Catch: all -> 0x03bb, PHI: r5 r6
      0x019c: PHI (r5v18 ??) = (r5v56 ??), (r5v57 ??), (r5v58 ??) binds: [B:96:0x0199, B:86:0x0167, B:92:0x0192] A[DONT_GENERATE, DONT_INLINE]
      0x019c: PHI (r6v14 em3) = (r6v8 em3), (r6v9 em3), (r6v16 em3) binds: [B:96:0x0199, B:86:0x0167, B:92:0x0192] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #10 {all -> 0x03bb, blocks: (B:146:0x02c3, B:147:0x02c9, B:155:0x02dd, B:156:0x02e3, B:158:0x02e9, B:160:0x02fb, B:165:0x0316, B:167:0x031a, B:171:0x032e, B:175:0x0345, B:177:0x035b, B:179:0x0365, B:181:0x036d, B:182:0x0375, B:153:0x02d9, B:143:0x02a6, B:141:0x0292, B:124:0x022b, B:128:0x0244, B:129:0x0248, B:113:0x01e0, B:115:0x0200, B:117:0x020a, B:120:0x0214, B:97:0x019c, B:105:0x01b3, B:110:0x01c2, B:96:0x0199, B:76:0x0141, B:78:0x0145, B:74:0x0131, B:70:0x011a, B:68:0x010e), top: B:208:0x010e }] */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018d, code lost:
    
        if (r0 != r12) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r28v0, types: [hdd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [n5g] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [t4a] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [t4a] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v18, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v36, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v40, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6, types: [t4a] */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70 */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v8, types: [t4a] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.la3 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hdd.f(la3):java.lang.Object");
    }
}
