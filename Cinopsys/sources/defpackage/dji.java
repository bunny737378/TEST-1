package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class dji {
    public static final String[] k = {"INSERT", "UPDATE", "DELETE"};
    public final tgd a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final boolean d;
    public final String[] f;
    public final yka g;
    public final vgl h;
    public final AtomicBoolean i = new AtomicBoolean(false);
    public et5 j = new np2((byte) 18);
    public final LinkedHashMap e = new LinkedHashMap();

    public dji(tgd tgdVar, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z) {
        String lowerCase;
        this.a = tgdVar;
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = z;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.e.put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.f = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.e.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap3 = this.e;
                linkedHashMap3.put(lowerCase4, jk8.R(lowerCase3, linkedHashMap3));
            }
        }
        this.g = new yka(this.f.length);
        this.h = new vgl(this.f.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(zmb zmbVar, la3 la3Var) {
        nii niiVar;
        if (la3Var instanceof nii) {
            niiVar = (nii) la3Var;
            int i = niiVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                niiVar.y = i - Integer.MIN_VALUE;
            } else {
                niiVar = new nii(this, la3Var);
            }
        } else {
            niiVar = new nii(this, la3Var);
        }
        Object objD = niiVar.w;
        int i2 = niiVar.y;
        ja3 ja3Var = null;
        int i3 = 2;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objD);
            tse tseVar = new tse(i3, ja3Var, (byte) 18);
            niiVar.v = zmbVar;
            niiVar.y = 1;
            objD = zmbVar.d("SELECT * FROM room_table_modification_log WHERE invalidated = 1", tseVar, niiVar);
            if (objD != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) niiVar.v;
            d26.N(objD);
            return set;
        }
        zmbVar = (zmb) niiVar.v;
        d26.N(objD);
        Set set2 = (Set) objD;
        if (!set2.isEmpty()) {
            niiVar.v = set2;
            niiVar.y = 2;
            if (ayc.x(zmbVar, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", niiVar) == jc3Var) {
                return jc3Var;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0084 A[PHI: r11
      0x0084: PHI (r11v4 bjd) = (r11v3 bjd), (r11v8 bjd) binds: [B:30:0x0082, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        if (r0 == r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a4, code lost:
    
        if (r0 == r2) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.bjd r11, defpackage.la3 r12) {
        /*
            r10 = this;
            woi r0 = defpackage.woi.a
            boolean r1 = r12 instanceof defpackage.pii
            if (r1 == 0) goto L15
            r1 = r12
            pii r1 = (defpackage.pii) r1
            int r2 = r1.y
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.y = r2
            goto L1a
        L15:
            pii r1 = new pii
            r1.<init>(r10, r12)
        L1a:
            java.lang.Object r12 = r1.w
            jc3 r2 = defpackage.jc3.q
            int r3 = r1.y
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 0
            r9 = 1
            if (r3 == 0) goto L4e
            if (r3 == r9) goto L48
            if (r3 == r7) goto L42
            if (r3 == r6) goto L3c
            if (r3 == r5) goto L38
            if (r3 == r4) goto L38
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r8
        L38:
            defpackage.d26.N(r12)
            goto La7
        L3c:
            bjd r11 = r1.v
            defpackage.d26.N(r12)
            goto L84
        L42:
            bjd r11 = r1.v
            defpackage.d26.N(r12)
            goto L79
        L48:
            bjd r11 = r1.v
            defpackage.d26.N(r12)
            goto L6e
        L4e:
            defpackage.d26.N(r12)
            java.lang.String r12 = "PRAGMA query_only"
            jjd r12 = r11.f0(r12)
            r12.Z()     // Catch: java.lang.Throwable -> Lba
            boolean r3 = r12.C()     // Catch: java.lang.Throwable -> Lba
            defpackage.bv3.l(r12, r8)
            if (r3 != 0) goto Lb9
            r1.v = r11
            r1.y = r9
            java.lang.String r12 = "PRAGMA temp_store = MEMORY"
            defpackage.ick.Q(r11, r12)
            if (r0 == r2) goto La6
        L6e:
            r1.v = r11
            r1.y = r7
            java.lang.String r12 = "PRAGMA recursive_triggers = 1"
            defpackage.ick.Q(r11, r12)
            if (r0 == r2) goto La6
        L79:
            r1.v = r11
            r1.y = r6
            java.lang.String r12 = "DROP TABLE IF EXISTS room_table_modification_log"
            defpackage.ick.Q(r11, r12)
            if (r0 == r2) goto La6
        L84:
            boolean r12 = r10.d
            java.lang.String r3 = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)"
            if (r12 == 0) goto L94
            r1.v = r8
            r1.y = r5
            defpackage.ick.Q(r11, r3)
            if (r0 != r2) goto La7
            goto La6
        L94:
            java.lang.String r12 = ""
            r5 = 0
            java.lang.String r6 = "TEMP"
            java.lang.String r12 = defpackage.edg.B0(r3, r6, r12, r5)
            r1.v = r8
            r1.y = r4
            defpackage.ick.Q(r11, r12)
            if (r0 != r2) goto La7
        La6:
            return r2
        La7:
            yka r10 = r10.g
            java.util.concurrent.locks.ReentrantLock r11 = r10.a
            r11.lock()
            r10.d = r9     // Catch: java.lang.Throwable -> Lb4
            r11.unlock()
            return r0
        Lb4:
            r10 = move-exception
            r11.unlock()
            throw r10
        Lb9:
            return r0
        Lba:
            r10 = move-exception
            throw r10     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            r11 = move-exception
            defpackage.bv3.l(r12, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dji.b(bjd, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) throws Throwable {
        tii tiiVar;
        ai2 ai2Var;
        Object value;
        int[] iArr;
        if (la3Var instanceof tii) {
            tiiVar = (tii) la3Var;
            int i = tiiVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                tiiVar.y = i - Integer.MIN_VALUE;
            } else {
                tiiVar = new tii(this, la3Var);
            }
        } else {
            tiiVar = new tii(this, la3Var);
        }
        Object objI = tiiVar.w;
        int i2 = tiiVar.y;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(objI);
            tgd tgdVar = this.a;
            ai2 ai2Var2 = tgdVar.e;
            boolean zO = ai2Var2.o();
            tp4 tp4Var = tp4.q;
            if (!zO) {
                return tp4Var;
            }
            try {
                if (!this.i.compareAndSet(true, false) || !((Boolean) this.j.b()).booleanValue()) {
                    ai2Var2.l0();
                    return tp4Var;
                }
                sb2 sb2Var = new sb2(this, ja3Var, (byte) 8);
                tiiVar.v = ai2Var2;
                tiiVar.y = 1;
                objI = tgdVar.i(false, sb2Var, tiiVar);
                jc3 jc3Var = jc3.q;
                if (objI == jc3Var) {
                    return jc3Var;
                }
                ai2Var = ai2Var2;
            } catch (Throwable th) {
                th = th;
                ai2Var = ai2Var2;
                ai2Var.l0();
                throw th;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ai2Var = tiiVar.v;
            try {
                d26.N(objI);
            } catch (Throwable th2) {
                th = th2;
                ai2Var.l0();
                throw th;
            }
        }
        Set set = (Set) objI;
        if (!set.isEmpty()) {
            vgl vglVar = this.h;
            set.getClass();
            if (!set.isEmpty()) {
                n5g n5gVar = (n5g) vglVar.t;
                do {
                    value = n5gVar.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                } while (!n5gVar.i(value, iArr));
            }
        }
        ai2Var.l0();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0088  */
    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0091  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (defpackage.ayc.x(r1, r3, r4) != r8) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c6, code lost:
    
        if (defpackage.ayc.x(r11, r3, r4) == r8) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c8, code lost:
    
        return r8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00c6 -> B:27:0x00c9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.zmb r18, int r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dji.d(zmb, int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0070 -> B:19:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.zmb r8, int r9, defpackage.la3 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.yii
            if (r0 == 0) goto L13
            r0 = r10
            yii r0 = (defpackage.yii) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            yii r0 = new yii
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.A
            int r1 = r0.C
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            byte r7 = r0.z
            int r8 = r0.y
            java.lang.String[] r9 = r0.x
            java.lang.String r1 = r0.w
            zmb r3 = r0.v
            defpackage.d26.N(r10)
            r10 = r9
            r9 = r3
            goto L73
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L38:
            defpackage.d26.N(r10)
            java.lang.String[] r7 = r7.f
            r7 = r7[r9]
            java.lang.String[] r9 = defpackage.dji.k
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4a:
            if (r8 >= r7) goto L75
            r3 = r10[r8]
            java.lang.String r4 = "room_table_modification_trigger_"
            java.lang.String r5 = "_"
            java.lang.String r3 = defpackage.cg5.n(r4, r1, r5, r3)
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            java.lang.String r5 = "`"
            java.lang.String r3 = defpackage.lra.p(r4, r3, r5)
            r0.v = r9
            r0.w = r1
            r0.x = r10
            r0.y = r8
            r0.z = r7
            r0.C = r2
            java.lang.Object r3 = defpackage.ayc.x(r9, r3, r0)
            jc3 r4 = defpackage.jc3.q
            if (r3 != r4) goto L73
            return r4
        L73:
            int r8 = r8 + r2
            goto L4a
        L75:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dji.e(zmb, int, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(la3 la3Var) {
        aji ajiVar;
        ai2 ai2Var;
        if (la3Var instanceof aji) {
            ajiVar = (aji) la3Var;
            int i = ajiVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajiVar.y = i - Integer.MIN_VALUE;
            } else {
                ajiVar = new aji(this, la3Var);
            }
        } else {
            ajiVar = new aji(this, la3Var);
        }
        Object obj = ajiVar.w;
        int i2 = ajiVar.y;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            tgd tgdVar = this.a;
            ai2 ai2Var2 = tgdVar.e;
            if (ai2Var2.o()) {
                try {
                    ka0 ka0Var = new ka0((Object) this, ja3Var, (byte) 4);
                    ajiVar.v = ai2Var2;
                    ajiVar.y = 1;
                    Object objI = tgdVar.i(false, ka0Var, ajiVar);
                    jc3 jc3Var = jc3.q;
                    if (objI == jc3Var) {
                        return jc3Var;
                    }
                    ai2Var = ai2Var2;
                    ai2Var.l0();
                } catch (Throwable th) {
                    th = th;
                    ai2Var = ai2Var2;
                    ai2Var.l0();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ai2Var = ajiVar.v;
            try {
                d26.N(obj);
                ai2Var.l0();
            } catch (Throwable th2) {
                th = th2;
                ai2Var.l0();
                throw th;
            }
        }
        return woi.a;
    }
}
