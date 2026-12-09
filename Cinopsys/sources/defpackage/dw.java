package defpackage;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class dw implements q3b {
    public final py A;
    public final CharSequence B;
    public final lh7 C;
    public w1 D;
    public final boolean E;
    public final int F;
    public final int G;
    public final String q;
    public final t5h t;
    public final List u;
    public final List v;
    public final fn5 w;
    public final pd8 x;
    public final w04 y;
    public final boolean z;

    /* JADX WARN: Code duplicated, block: B:111:0x0281  */
    /* JADX WARN: Code duplicated, block: B:173:0x0399  */
    /* JADX WARN: Code duplicated, block: B:175:0x039d  */
    /* JADX WARN: Code duplicated, block: B:176:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:179:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:180:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:185:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:193:0x03f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x03f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:19:0x0086  */
    /* JADX WARN: Code duplicated, block: B:208:0x0421  */
    /* JADX WARN: Code duplicated, block: B:210:0x0433  */
    /* JADX WARN: Code duplicated, block: B:242:0x0482 A[EDGE_INSN: B:242:0x0482->B:243:0x0491 BREAK  A[LOOP:11: B:209:0x0431->B:238:0x0475]] */
    /* JADX WARN: Code duplicated, block: B:244:0x0493  */
    /* JADX WARN: Code duplicated, block: B:246:0x049a  */
    /* JADX WARN: Code duplicated, block: B:250:0x04af  */
    /* JADX WARN: Code duplicated, block: B:252:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:277:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:279:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:281:0x0501  */
    /* JADX WARN: Code duplicated, block: B:284:0x050f  */
    /* JADX WARN: Code duplicated, block: B:286:0x0515  */
    /* JADX WARN: Code duplicated, block: B:288:0x051d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0533  */
    /* JADX WARN: Code duplicated, block: B:294:0x0536  */
    /* JADX WARN: Code duplicated, block: B:297:0x053c  */
    /* JADX WARN: Code duplicated, block: B:298:0x053f  */
    /* JADX WARN: Code duplicated, block: B:300:0x0557  */
    /* JADX WARN: Code duplicated, block: B:303:0x055c  */
    /* JADX WARN: Code duplicated, block: B:305:0x056a  */
    /* JADX WARN: Code duplicated, block: B:307:0x0574  */
    /* JADX WARN: Code duplicated, block: B:313:0x0591  */
    /* JADX WARN: Code duplicated, block: B:314:0x059d  */
    /* JADX WARN: Code duplicated, block: B:316:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:317:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:320:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:321:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:323:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:324:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:326:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:329:0x0603  */
    /* JADX WARN: Code duplicated, block: B:331:0x060f  */
    /* JADX WARN: Code duplicated, block: B:333:0x0616  */
    /* JADX WARN: Code duplicated, block: B:339:0x0624  */
    /* JADX WARN: Code duplicated, block: B:343:0x062e  */
    /* JADX WARN: Code duplicated, block: B:350:0x063d  */
    /* JADX WARN: Code duplicated, block: B:353:0x0676  */
    /* JADX WARN: Code duplicated, block: B:355:0x067c  */
    /* JADX WARN: Code duplicated, block: B:357:0x0689  */
    /* JADX WARN: Code duplicated, block: B:359:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:361:0x06b9 A[LOOP:8: B:360:0x06b7->B:361:0x06b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:364:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:366:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:368:0x06da  */
    /* JADX WARN: Code duplicated, block: B:370:0x06de  */
    /* JADX WARN: Code duplicated, block: B:371:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:373:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:375:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:384:0x071d  */
    /* JADX WARN: Code duplicated, block: B:389:0x0738  */
    /* JADX WARN: Code duplicated, block: B:391:0x0744  */
    /* JADX WARN: Code duplicated, block: B:393:0x074a  */
    /* JADX WARN: Code duplicated, block: B:450:0x088b  */
    /* JADX WARN: Code duplicated, block: B:454:0x089a  */
    /* JADX WARN: Code duplicated, block: B:456:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:458:0x08af  */
    /* JADX WARN: Code duplicated, block: B:460:0x08b5  */
    /* JADX WARN: Code duplicated, block: B:474:0x0900  */
    /* JADX WARN: Code duplicated, block: B:478:0x090c  */
    /* JADX WARN: Code duplicated, block: B:480:0x091d  */
    /* JADX WARN: Code duplicated, block: B:481:0x0922  */
    /* JADX WARN: Code duplicated, block: B:483:0x092d  */
    /* JADX WARN: Code duplicated, block: B:484:0x0934  */
    /* JADX WARN: Code duplicated, block: B:486:0x0939  */
    /* JADX WARN: Code duplicated, block: B:489:0x0942  */
    /* JADX WARN: Code duplicated, block: B:491:0x094e  */
    /* JADX WARN: Code duplicated, block: B:492:0x0951  */
    /* JADX WARN: Code duplicated, block: B:494:0x0955  */
    /* JADX WARN: Code duplicated, block: B:496:0x0975  */
    /* JADX WARN: Code duplicated, block: B:501:0x099e  */
    /* JADX WARN: Code duplicated, block: B:506:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:508:0x09ca A[LOOP:7: B:507:0x09c8->B:508:0x09ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:511:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:512:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:514:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:515:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:518:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:519:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:521:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:522:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:525:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:527:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:529:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:531:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:533:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:534:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:536:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:537:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:539:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:541:0x0a6a  */
    /* JADX WARN: Code duplicated, block: B:542:0x0a6d  */
    /* JADX WARN: Code duplicated, block: B:544:0x0a74 A[PHI: r6
      0x0a74: PHI (r6v12 int) = (r6v11 int), (r6v13 int) binds: [B:538:0x0a61, B:543:0x0a72] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:551:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:560:0x0627 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x0a87 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x0710 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x0478 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x04f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x04ee A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:506:0x09b2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [dw, java.lang.Object] */
    public dw(String str, t5h t5hVar, List list, List list2, fn5 fn5Var, pd8 pd8Var, w04 w04Var, boolean z) {
        boolean zBooleanValue;
        kd8 kd8VarB;
        Object obj;
        Typeface typefaceF0;
        boolean z2;
        CharSequence charSequence;
        Spannable spannableString;
        f2g f2gVar;
        kkb kkbVar;
        t3b t3bVar;
        boolean z3;
        yu7 yu7Var;
        float fQ0;
        int length;
        int i;
        boolean z4;
        boolean z5;
        int i2;
        e5 e5Var;
        int iMin;
        int i3;
        boolean zIsRtl;
        int size;
        int i4;
        boolean z6;
        pjb pjbVar;
        Object obj2;
        a5h a5hVarB;
        boolean z7;
        f2g f2gVarB;
        f2g f2gVarC;
        char cCharAt;
        h4h h4hVar;
        float f;
        t3b t3bVar2;
        ArrayList arrayList;
        int size2;
        int i5;
        gn5 gn5Var;
        f2g f2gVar2;
        n20 n20Var;
        int size3;
        int i6;
        int[] iArr;
        int size4;
        int i7;
        int i8;
        int i9;
        int i10;
        int size5;
        f2g f2gVarD;
        int i11;
        ArrayList arrayList2;
        f2g f2gVar3;
        int i12;
        int i13;
        int size6;
        int i14;
        boolean z8;
        w04 w04Var2;
        List list3;
        h4h h4hVar2;
        float f2;
        int size7;
        int i15;
        w04 w04Var3;
        int size8;
        int i16;
        dw dwVar;
        int i17;
        long jB;
        long j;
        int i18;
        long jB2;
        boolean zA;
        int i19;
        int i20;
        int i21;
        int i22;
        Object obj3;
        gq1 gq1Var;
        float f3;
        w04 w04Var4;
        float fP0;
        long j2;
        long jB3;
        float fC;
        int size9;
        int i23;
        a40 a40Var;
        x30 x30Var;
        List list4;
        int i24;
        a40 a40Var2;
        Object obj4;
        w04 w04Var5;
        int i25;
        int i26;
        int i27;
        a40 a40Var3;
        Object obj5;
        f2g f2gVar4;
        long j3;
        long j4;
        long jB4;
        long j5;
        float fC2;
        long jB5;
        float fC3;
        pjb pjbVar2;
        CharSequence charSequence2;
        pjb pjbVar3;
        ?? obj6 = new Object();
        obj6.q = str;
        obj6.t = t5hVar;
        obj6.u = list;
        obj6.v = list2;
        obj6.w = fn5Var;
        obj6.x = pd8Var;
        obj6.y = w04Var;
        obj6.z = z;
        float fB = w04Var.b();
        py pyVar = new py(1);
        ((TextPaint) pyVar).density = fB;
        pyVar.b = j0h.b;
        pyVar.c = (byte) 3;
        pyVar.d = wie.d;
        obj6.A = pyVar;
        boolean zR0 = leg.r0(t5hVar);
        f2g f2gVar5 = t5hVar.a;
        t3b t3bVar3 = t5hVar.b;
        byte b = 0;
        if (zR0) {
            vgl vglVar = no4.a;
            vgl vglVar2 = no4.a;
            d5g d5gVarP = (d5g) vglVar2.t;
            if (d5gVarP == null) {
                if (io4.d()) {
                    d5gVarP = vglVar2.p();
                    vglVar2.t = d5gVarP;
                } else {
                    d5gVarP = wpa.y0;
                }
            }
            zBooleanValue = ((Boolean) d5gVarP.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        obj6.E = zBooleanValue;
        int i28 = t3bVar3.c;
        pd8 pd8Var2 = f2gVar5.l;
        if (pd8Var2 != null) {
            kd8VarB = pd8Var2.q.isEmpty() ? null : pd8Var2.b(0);
            kd8VarB = kd8VarB == null ? pd8Var.b(0) : kd8VarB;
        }
        obj6.F = leg.R0(i28, kd8VarB);
        obj6.G = -1;
        cw cwVar = new cw(obj6, b);
        e5h e5hVar = t3bVar3.j;
        e5hVar = e5hVar == null ? e5h.c : e5hVar;
        pyVar.setFlags(e5hVar.b ? pyVar.getFlags() | 128 : pyVar.getFlags() & (-129));
        int i29 = e5hVar.a;
        if (i29 == 1) {
            pyVar.setFlags(pyVar.getFlags() | 64);
            pyVar.setHinting(0);
        } else if (i29 == 2) {
            pyVar.setFlags(pyVar.getFlags() & (-65));
            pyVar.setHinting(1);
        } else if (i29 == 3) {
            pyVar.setFlags(pyVar.getFlags() & (-65));
            pyVar.setHinting(0);
        } else {
            pyVar.getFlags();
        }
        int size10 = list.size();
        int i30 = 0;
        while (true) {
            if (i30 >= size10) {
                obj = null;
                break;
            }
            obj = list.get(i30);
            if (((a40) obj).a instanceof f2g) {
                break;
            } else {
                i30++;
            }
        }
        boolean z9 = obj != null;
        pd8 pd8Var3 = obj6.x;
        long j6 = f2gVar5.c;
        po5 po5Var = f2gVar5.d;
        fo5 fo5Var = f2gVar5.e;
        String str2 = f2gVar5.h;
        e4h e4hVar = f2gVar5.b;
        f4h f4hVar = f2gVar5.k;
        long j7 = f2gVar5.i;
        long jB6 = e6h.b(j6);
        boolean z10 = z9;
        if (f6h.a(jB6, 4294967296L)) {
            pyVar.setTextSize(w04Var.W0(j6));
        } else if (f6h.a(jB6, 8589934592L)) {
            pyVar.setTextSize(e6h.c(j6) * pyVar.getTextSize());
        }
        gn5 gn5Var2 = f2gVar5.g;
        if (gn5Var2 != null || fo5Var != null || po5Var != null) {
            po5Var = po5Var == null ? po5.x : po5Var;
            int i31 = fo5Var != null ? fo5Var.a : 0;
            io5 io5Var = f2gVar5.f;
            int i32 = io5Var != null ? io5Var.a : 65535;
            dw dwVar2 = (dw) cwVar.t;
            tki tkiVarB = ((hn5) dwVar2.w).b(gn5Var2, po5Var, i31, i32);
            if (tkiVarB instanceof ski) {
                Object obj7 = ((ski) tkiVarB).q;
                obj7.getClass();
                typefaceF0 = (Typeface) obj7;
            } else {
                w1 w1Var = new w1(tkiVarB, dwVar2.D);
                dwVar2.D = w1Var;
                typefaceF0 = w1Var.f0();
            }
            pyVar.setTypeface(typefaceF0);
        }
        pd8 pd8Var4 = f2gVar5.l;
        ck7.R(pyVar, pd8Var4 == null ? pd8Var3 : pd8Var4);
        if (str2 != null && !str2.equals("")) {
            pyVar.setFontFeatureSettings(str2);
        }
        if (f4hVar != null && !f4hVar.equals(f4h.c)) {
            pyVar.setTextScaleX(pyVar.getTextScaleX() * f4hVar.a);
            pyVar.setTextSkewX(pyVar.getTextSkewX() + f4hVar.b);
        }
        pyVar.d(e4hVar.b());
        pyVar.c(e4hVar.c(), 9205357640488583168L, e4hVar.a());
        pyVar.f(f2gVar5.o);
        pyVar.g(f2gVar5.n);
        pyVar.e(f2gVar5.q);
        if (f6h.a(e6h.b(j7), 4294967296L) && e6h.c(j7) != 0.0f) {
            float textScaleX = pyVar.getTextScaleX() * pyVar.getTextSize();
            float fW0 = w04Var.W0(j7);
            if (textScaleX != 0.0f) {
                pyVar.setLetterSpacing(fW0 / textScaleX);
            }
        } else if (f6h.a(e6h.b(j7), 8589934592L)) {
            pyVar.setLetterSpacing(e6h.c(j7));
        }
        long j8 = f2gVar5.m;
        ge1 ge1Var = f2gVar5.j;
        boolean z11 = z10 && f6h.a(e6h.b(j7), 4294967296L) && e6h.c(j7) != 0.0f;
        ned nedVar = in2.u;
        boolean z12 = (ili.a(j8, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar)) || ili.a(j8, 0L)) ? false : true;
        if (ge1Var != null) {
            float f4 = ge1Var.a;
            if (Math.abs(f4) > Float.MAX_VALUE || f4 == 0.0f) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        f2g f2gVar6 = (z11 || z12 || z2) ? new f2g(0L, 0L, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, z11 ? j7 : qt.M(Float.NaN, 0L), z2 ? ge1Var : null, (f4h) null, (pd8) null, z12 ? j8 : rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), (j0h) null, (wie) null, 63103) : null;
        List list5 = obj6.u;
        if (f2gVar6 != null) {
            int size11 = list5.size() + 1;
            ArrayList arrayList3 = new ArrayList(size11);
            int i33 = 0;
            while (i33 < size11) {
                arrayList3.add(i33 == 0 ? new a40(0, obj6.q.length(), f2gVar6) : (a40) obj6.u.get(i33 - 1));
                i33++;
            }
            list5 = arrayList3;
        }
        String str3 = obj6.q;
        float textSize = obj6.A.getTextSize();
        t5h t5hVar2 = obj6.t;
        List list6 = obj6.u;
        List list7 = obj6.v;
        w04 w04Var6 = obj6.y;
        boolean z13 = obj6.E;
        boolean z14 = obj6.z;
        String str4 = obj6.q;
        int i34 = obj6.G;
        if (i34 == -1) {
            i34 = (str4.length() > 512 || xcg.L0(str4, '\n')) ? 1 : 0;
            obj6.G = i34;
        }
        boolean z15 = i34 == 1;
        pd8 pd8Var5 = obj6.x;
        aw awVar = bw.a;
        if (z13 && io4.d()) {
            kkb kkbVar2 = t5hVar2.c;
            vo4 vo4Var = (kkbVar2 == null || (pjbVar3 = kkbVar2.b) == null) ? null : new vo4(pjbVar3.b);
            CharSequence charSequenceH = io4.a().h(0, str3.length(), (vo4Var == null || vo4Var.a != 2) ? 0 : 1, str3);
            charSequenceH.getClass();
            charSequence = charSequenceH;
        } else {
            charSequence = str3;
        }
        if (list5.isEmpty() && list7.isEmpty() && e77.i(t5hVar2.b.e, h4h.c)) {
            dwVar = obj6;
            charSequence2 = charSequence;
            if ((t5hVar2.b.d & 1095216660480L) != 0) {
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                f2gVar = t5hVar2.a;
                kkbVar = t5hVar2.c;
                t3bVar = t5hVar2.b;
                boolean z16 = z15;
                if (e77.i(f2gVar.n, j0h.c)) {
                    spannableString.setSpan(bw.a, 0, str3.length(), 33);
                }
                if (kkbVar != null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                byte b2 = 6;
                if (z3) {
                    if (z14) {
                        yu7Var = t3bVar.g;
                        if (yu7Var == null) {
                        }
                        fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                        if (Float.isNaN(fQ0)) {
                            i2 = 0;
                        } else {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length() + 1;
                            }
                            int i35 = length;
                            i = yu7Var.b;
                            if ((i & 1) != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if ((i & 16) != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            i2 = 0;
                            spannableString.setSpan(new zu7(fQ0, i35, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                        }
                    } else {
                        yu7Var = t3bVar.g;
                        if (yu7Var == null) {
                        }
                        fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                        if (Float.isNaN(fQ0)) {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length() + 1;
                            }
                            int i36 = length;
                            i = yu7Var.b;
                            if ((i & 1) != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if ((i & 16) != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            i2 = 0;
                            spannableString.setSpan(new zu7(fQ0, i36, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                        } else {
                            i2 = 0;
                        }
                    }
                } else if (z14) {
                    yu7Var = t3bVar.g;
                    if (yu7Var == null) {
                    }
                    fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                    if (Float.isNaN(fQ0)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length() + 1;
                        }
                        int i37 = length;
                        i = yu7Var.b;
                        if ((i & 1) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if ((i & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        i2 = 0;
                        spannableString.setSpan(new zu7(fQ0, i37, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                    } else {
                        i2 = 0;
                    }
                } else {
                    yu7Var = t3bVar.g;
                    if (yu7Var == null) {
                    }
                    fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                    if (Float.isNaN(fQ0)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length() + 1;
                        }
                        int i38 = length;
                        i = yu7Var.b;
                        if ((i & 1) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if ((i & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        i2 = 0;
                        spannableString.setSpan(new zu7(fQ0, i38, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                    } else {
                        i2 = 0;
                    }
                }
                h4hVar = t3bVar.e;
                if (h4hVar != null) {
                    j3 = h4hVar.a;
                    j4 = h4hVar.b;
                    if (!e6h.a(j3, qt.D(i2))) {
                        jB4 = e6h.b(j3);
                        f = textSize;
                        if (f6h.a(jB4, 4294967296L)) {
                            fC2 = w04Var6.W0(j3);
                            t3bVar2 = t3bVar;
                            j5 = 8589934592L;
                        } else {
                            t3bVar2 = t3bVar;
                            j5 = 8589934592L;
                            if (f6h.a(jB4, 8589934592L)) {
                                fC2 = e6h.c(j3) * f;
                            } else {
                                fC2 = 0.0f;
                            }
                        }
                        jB5 = e6h.b(j4);
                        if (f6h.a(jB5, 4294967296L)) {
                            fC3 = w04Var6.W0(j4);
                        } else if (f6h.a(jB5, j5)) {
                            fC3 = e6h.c(j4) * f;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    } else {
                        jB4 = e6h.b(j3);
                        f = textSize;
                        if (f6h.a(jB4, 4294967296L)) {
                            fC2 = w04Var6.W0(j3);
                            t3bVar2 = t3bVar;
                            j5 = 8589934592L;
                        } else {
                            t3bVar2 = t3bVar;
                            j5 = 8589934592L;
                            if (f6h.a(jB4, 8589934592L)) {
                                fC2 = e6h.c(j3) * f;
                            } else {
                                fC2 = 0.0f;
                            }
                        }
                        jB5 = e6h.b(j4);
                        if (f6h.a(jB5, 4294967296L)) {
                            fC3 = w04Var6.W0(j4);
                        } else if (f6h.a(jB5, j5)) {
                            fC3 = e6h.c(j4) * f;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                } else {
                    f = textSize;
                    t3bVar2 = t3bVar;
                }
                arrayList = new ArrayList(list5.size());
                size2 = list5.size();
                for (i5 = 0; i5 < size2; i5++) {
                    a40Var3 = (a40) list5.get(i5);
                    obj5 = a40Var3.a;
                    if (obj5 instanceof f2g) {
                        f2gVar4 = (f2g) obj5;
                        if (f2gVar4.g == null) {
                            arrayList.add(a40Var3);
                        } else {
                            arrayList.add(a40Var3);
                        }
                    }
                }
                gn5Var = f2gVar.g;
                if (gn5Var != null) {
                    f2gVar2 = new f2g(0L, 0L, f2gVar.d, f2gVar.e, f2gVar.f, gn5Var, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65475);
                } else {
                    f2gVar2 = new f2g(0L, 0L, f2gVar.d, f2gVar.e, f2gVar.f, gn5Var, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65475);
                }
                n20Var = new n20(spannableString, cwVar, (byte) 7);
                if (arrayList.size() > 1) {
                    size3 = arrayList.size();
                    i6 = size3 << 1;
                    iArr = new int[i6];
                    size4 = arrayList.size();
                    for (i7 = 0; i7 < size4; i7++) {
                        a40 a40Var4 = (a40) arrayList.get(i7);
                        iArr[i7] = a40Var4.b;
                        iArr[i7 + size3] = a40Var4.c;
                    }
                    if (i6 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i6 == 0) {
                        vbd.m("Array is empty.");
                        throw null;
                    }
                    i8 = iArr[0];
                    i9 = 0;
                    while (i9 < i6) {
                        i10 = iArr[i9];
                        if (i10 == i8) {
                            arrayList2 = arrayList;
                            f2gVar3 = f2gVar2;
                        } else {
                            size5 = arrayList.size();
                            f2gVarD = f2gVar2;
                            i11 = 0;
                            while (i11 < size5) {
                                a40 a40Var5 = (a40) arrayList.get(i11);
                                ArrayList arrayList4 = arrayList;
                                i12 = a40Var5.b;
                                f2g f2gVar7 = f2gVar2;
                                i13 = a40Var5.c;
                                if (i12 == i13) {
                                }
                                i11++;
                                arrayList = arrayList4;
                                f2gVar2 = f2gVar7;
                            }
                            arrayList2 = arrayList;
                            f2gVar3 = f2gVar2;
                            if (f2gVarD != null) {
                                n20Var.g(f2gVarD, Integer.valueOf(i8), Integer.valueOf(i10));
                            }
                            i8 = i10;
                        }
                        i9++;
                        arrayList = arrayList2;
                        f2gVar2 = f2gVar3;
                    }
                } else if (!arrayList.isEmpty()) {
                    f2g f2gVar8 = (f2g) ((a40) arrayList.get(0)).a;
                    n20Var.g(f2gVar2 != null ? f2gVar2.d(f2gVar8) : f2gVar8, Integer.valueOf(((a40) arrayList.get(0)).b), Integer.valueOf(((a40) arrayList.get(0)).c));
                }
                size6 = list5.size();
                i14 = 0;
                z8 = false;
                while (i14 < size6) {
                    a40Var2 = (a40) list5.get(i14);
                    obj4 = a40Var2.a;
                    if (obj4 instanceof f2g) {
                        i25 = a40Var2.b;
                        int i39 = a40Var2.c;
                        if (i25 >= 0) {
                            size6 = size6;
                            i14 = i14;
                            w04Var5 = w04Var6;
                        } else {
                            size6 = size6;
                            i14 = i14;
                            w04Var5 = w04Var6;
                        }
                    } else {
                        size6 = size6;
                        i14 = i14;
                        w04Var5 = w04Var6;
                    }
                    i14++;
                    w04Var6 = w04Var5;
                    size6 = size6;
                }
                w04Var2 = w04Var6;
                if (z8) {
                    size9 = list5.size();
                    i23 = 0;
                    while (i23 < size9) {
                        a40Var = (a40) list5.get(i23);
                        x30Var = (x30) a40Var.a;
                        if (x30Var instanceof f2g) {
                            i24 = a40Var.b;
                            int i40 = a40Var.c;
                            if (i24 >= 0) {
                                list4 = list7;
                            } else {
                                list4 = list7;
                            }
                        } else {
                            list4 = list7;
                        }
                        i23++;
                        list7 = list4;
                    }
                }
                list3 = list7;
                h4hVar2 = t3bVar2.e;
                if (h4hVar2 != null) {
                    j2 = h4hVar2.a;
                    jB3 = e6h.b(j2);
                    if (f6h.a(jB3, 4294967296L)) {
                        fC = w04Var2.W0(j2);
                    } else if (f6h.a(jB3, 8589934592L)) {
                        fC = e6h.c(j2) * f;
                    } else {
                        fC = 0.0f;
                    }
                    f2 = fC;
                } else {
                    f2 = 0.0f;
                }
                size7 = list5.size();
                i15 = 0;
                while (i15 < size7) {
                    a40 a40Var6 = (a40) list5.get(i15);
                    obj3 = a40Var6.a;
                    if (obj3 instanceof gq1) {
                        gq1Var = (gq1) obj3;
                    } else {
                        gq1Var = null;
                    }
                    if (gq1Var != null) {
                        f3 = f;
                        fP0 = leg.P0(gq1Var.c(), f3, w04Var2);
                        float fP1 = leg.P0(gq1Var.a(), f3, w04Var2);
                        float fP2 = leg.P0(gq1Var.b(), f3, w04Var2);
                        if (Float.isNaN(fP0)) {
                        }
                        i15++;
                        f = f3;
                        w04Var2 = w04Var4;
                    } else {
                        f3 = f;
                    }
                    w04Var4 = w04Var2;
                    i15++;
                    f = f3;
                    w04Var2 = w04Var4;
                }
                w04Var3 = w04Var2;
                size8 = list3.size();
                for (i16 = 0; i16 < size8; i16++) {
                    a40 a40Var7 = (a40) list3.get(i16);
                    oib oibVar = (oib) a40Var7.a;
                    int i41 = a40Var7.b;
                    int i42 = a40Var7.c;
                    for (Object obj8 : spannableString.getSpans(i41, i42, pki.class)) {
                        spannableString.removeSpan((pki) obj8);
                    }
                    float fC4 = e6h.c(oibVar.b());
                    jB = e6h.b(oibVar.b());
                    if (f6h.a(jB, 4294967296L)) {
                        j = 8589934592L;
                        i18 = 0;
                    } else {
                        j = 8589934592L;
                        if (f6h.a(jB, 8589934592L)) {
                            i18 = 1;
                        } else {
                            i18 = 2;
                        }
                    }
                    float fC5 = e6h.c(oibVar.a());
                    jB2 = e6h.b(oibVar.a());
                    if (f6h.a(jB2, 4294967296L)) {
                        i19 = 1;
                        i20 = 0;
                    } else {
                        zA = f6h.a(jB2, j);
                        i19 = 1;
                        if (zA) {
                            i20 = 1;
                        } else {
                            i20 = 2;
                        }
                    }
                    if (dbb.z(i19, i19)) {
                        i22 = 0;
                    } else if (dbb.z(i19, 2)) {
                        i22 = i19;
                    } else if (dbb.z(i19, 3)) {
                        i22 = 2;
                    } else {
                        i21 = 4;
                        if (dbb.z(i19, 4)) {
                            i22 = 3;
                        } else if (dbb.z(i19, 5)) {
                            i22 = i21;
                        } else {
                            i21 = 6;
                            if (dbb.z(i19, 6)) {
                                i22 = 5;
                            } else {
                                if (!dbb.z(i19, 7)) {
                                    ds.r("Invalid PlaceholderVerticalAlign");
                                    throw null;
                                }
                                i22 = i21;
                            }
                        }
                    }
                    pib pibVar = new pib(fC4, i18, fC5, i20, w04Var3, i22);
                    w04Var3 = w04Var3;
                    spannableString.setSpan(pibVar, i41, i42, 33);
                }
                dwVar = this;
                charSequence2 = spannableString;
            }
        } else {
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            f2gVar = t5hVar2.a;
            kkbVar = t5hVar2.c;
            t3bVar = t5hVar2.b;
            boolean z17 = z15;
            if (e77.i(f2gVar.n, j0h.c)) {
                spannableString.setSpan(bw.a, 0, str3.length(), 33);
            }
            if (kkbVar != null || (pjbVar2 = kkbVar.b) == null) {
                z3 = false;
            } else {
                z3 = pjbVar2.a;
            }
            byte b3 = 6;
            if (z3 || t3bVar.g != null) {
                if (z14 || z17 || !list7.isEmpty()) {
                    yu7Var = t3bVar.g;
                    yu7Var = yu7Var == null ? yu7.d : yu7Var;
                    fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                    if (Float.isNaN(fQ0)) {
                        if (spannableString.length() != 0 || xcg.Y0(spannableString) == '\n') {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                        int i310 = length;
                        i = yu7Var.b;
                        if ((i & 1) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if ((i & 16) != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        i2 = 0;
                        spannableString.setSpan(new zu7(fQ0, i310, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                    }
                } else {
                    h4h h4hVar3 = t3bVar.e;
                    if (e77.i(h4hVar3 == null ? h4h.c : h4hVar3, h4h.c)) {
                        ge1 ge1Var2 = f2gVar.j;
                        if (ge1Var2 != null) {
                            float f5 = ge1Var2.a;
                            if (Math.abs(f5) > Float.MAX_VALUE || f5 == 0.0f) {
                                e5Var = new e5(t5hVar2, pd8Var5, b3);
                                iMin = Math.min(spannableString.length(), 512);
                                i3 = 0;
                                while (true) {
                                    if (i3 < iMin) {
                                        if (spannableString.length() > 512) {
                                            zIsRtl = ((TextDirectionHeuristic) e5Var.b()).isRtl(spannableString, 0, spannableString.length());
                                            break;
                                        }
                                        break;
                                    }
                                    cCharAt = spannableString.charAt(i3);
                                    if ((1424 <= cCharAt || cCharAt >= 2304) && cCharAt != 8206 && cCharAt != 8207 && ((8234 > cCharAt || cCharAt >= 8239) && ((8294 > cCharAt || cCharAt >= 8298) && ((55296 > cCharAt || cCharAt >= 57344) && ((64285 > cCharAt || cCharAt >= 65024) && (65136 > cCharAt || cCharAt >= 65279)))))) {
                                    }
                                    zIsRtl = true;
                                    break;
                                }
                                if (zIsRtl) {
                                    yu7Var = t3bVar.g;
                                    if (yu7Var == null) {
                                    }
                                    fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                                    if (Float.isNaN(fQ0)) {
                                        if (spannableString.length() != 0) {
                                            length = spannableString.length() + 1;
                                        } else {
                                            length = spannableString.length() + 1;
                                        }
                                        int i311 = length;
                                        i = yu7Var.b;
                                        if ((i & 1) != 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if ((i & 16) != 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        i2 = 0;
                                        spannableString.setSpan(new zu7(fQ0, i311, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                                    }
                                } else {
                                    size = list6.size();
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < size) {
                                            obj2 = ((a40) list6.get(i4)).a;
                                            if ((obj2 instanceof f2g) || !bw.a((f2g) obj2)) {
                                                if (!(obj2 instanceof pv7) && (a5hVarB = ((pv7) obj2).b()) != null) {
                                                    f2g f2gVarD2 = a5hVarB.d();
                                                    if (f2gVarD2 != null) {
                                                        z7 = true;
                                                        if (bw.a(f2gVarD2)) {
                                                        }
                                                    } else {
                                                        z7 = true;
                                                    }
                                                    f2g f2gVarA = a5hVarB.a();
                                                    if ((f2gVarA == null || bw.a(f2gVarA) != z7) && (((f2gVarB = a5hVarB.b()) == null || bw.a(f2gVarB) != z7) && ((f2gVarC = a5hVarB.c()) == null || bw.a(f2gVarC) != z7))) {
                                                    }
                                                }
                                                i4++;
                                            }
                                        } else {
                                            if (kkbVar != null || (pjbVar = kkbVar.b) == null) {
                                                z6 = false;
                                            } else {
                                                z6 = pjbVar.a;
                                            }
                                            if (z6) {
                                            }
                                        }
                                        yu7Var = t3bVar.g;
                                        if (yu7Var == null) {
                                        }
                                        fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                                        if (Float.isNaN(fQ0)) {
                                            if (spannableString.length() != 0) {
                                                length = spannableString.length() + 1;
                                            } else {
                                                length = spannableString.length() + 1;
                                            }
                                            int i312 = length;
                                            i = yu7Var.b;
                                            if ((i & 1) != 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if ((i & 16) != 0) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            i2 = 0;
                                            spannableString.setSpan(new zu7(fQ0, i312, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                                        }
                                    }
                                }
                            } else {
                                yu7Var = t3bVar.g;
                                if (yu7Var == null) {
                                }
                                fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                                if (Float.isNaN(fQ0)) {
                                    if (spannableString.length() != 0) {
                                        length = spannableString.length() + 1;
                                    } else {
                                        length = spannableString.length() + 1;
                                    }
                                    int i313 = length;
                                    i = yu7Var.b;
                                    if ((i & 1) != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if ((i & 16) != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    i2 = 0;
                                    spannableString.setSpan(new zu7(fQ0, i313, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                                }
                            }
                        } else {
                            e5Var = new e5(t5hVar2, pd8Var5, b3);
                            iMin = Math.min(spannableString.length(), 512);
                            i3 = 0;
                            while (true) {
                                if (i3 < iMin) {
                                    if (spannableString.length() > 512) {
                                        zIsRtl = ((TextDirectionHeuristic) e5Var.b()).isRtl(spannableString, 0, spannableString.length());
                                        break;
                                    }
                                    break;
                                }
                                cCharAt = spannableString.charAt(i3);
                                i3 = 1424 <= cCharAt ? i3 + 1 : i3 + 1;
                                zIsRtl = true;
                                break;
                            }
                            if (zIsRtl) {
                                size = list6.size();
                                i4 = 0;
                                while (true) {
                                    if (i4 < size) {
                                        obj2 = ((a40) list6.get(i4)).a;
                                        if (obj2 instanceof f2g) {
                                            if (!(obj2 instanceof pv7)) {
                                            }
                                            i4++;
                                        } else {
                                            if (!(obj2 instanceof pv7)) {
                                            }
                                            i4++;
                                        }
                                    } else {
                                        if (kkbVar != null) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                        }
                                    }
                                    yu7Var = t3bVar.g;
                                    if (yu7Var == null) {
                                    }
                                    fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                                    if (Float.isNaN(fQ0)) {
                                        if (spannableString.length() != 0) {
                                            length = spannableString.length() + 1;
                                        } else {
                                            length = spannableString.length() + 1;
                                        }
                                        int i314 = length;
                                        i = yu7Var.b;
                                        if ((i & 1) != 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if ((i & 16) != 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        i2 = 0;
                                        spannableString.setSpan(new zu7(fQ0, i314, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                                    }
                                }
                            } else {
                                yu7Var = t3bVar.g;
                                if (yu7Var == null) {
                                }
                                fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                                if (Float.isNaN(fQ0)) {
                                    if (spannableString.length() != 0) {
                                        length = spannableString.length() + 1;
                                    } else {
                                        length = spannableString.length() + 1;
                                    }
                                    int i315 = length;
                                    i = yu7Var.b;
                                    if ((i & 1) != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if ((i & 16) != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    i2 = 0;
                                    spannableString.setSpan(new zu7(fQ0, i315, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                                }
                            }
                        }
                    } else {
                        yu7Var = t3bVar.g;
                        if (yu7Var == null) {
                        }
                        fQ0 = leg.Q0(t3bVar.d, textSize, w04Var6);
                        if (Float.isNaN(fQ0)) {
                            if (spannableString.length() != 0) {
                                length = spannableString.length() + 1;
                            } else {
                                length = spannableString.length() + 1;
                            }
                            int i316 = length;
                            i = yu7Var.b;
                            if ((i & 1) != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if ((i & 16) != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            i2 = 0;
                            spannableString.setSpan(new zu7(fQ0, i316, z4, z5, yu7Var.a, yu7Var.c), 0, spannableString.length(), 33);
                        }
                    }
                }
                h4hVar = t3bVar.e;
                if (h4hVar != null) {
                    j3 = h4hVar.a;
                    j4 = h4hVar.b;
                    if ((!e6h.a(j3, qt.D(i2)) && e6h.a(j4, qt.D(i2))) || (j3 & 1095216660480L) == 0 || (j4 & 1095216660480L) == 0) {
                        f = textSize;
                        t3bVar2 = t3bVar;
                    } else {
                        jB4 = e6h.b(j3);
                        f = textSize;
                        if (f6h.a(jB4, 4294967296L)) {
                            fC2 = w04Var6.W0(j3);
                            t3bVar2 = t3bVar;
                            j5 = 8589934592L;
                        } else {
                            t3bVar2 = t3bVar;
                            j5 = 8589934592L;
                            if (f6h.a(jB4, 8589934592L)) {
                                fC2 = e6h.c(j3) * f;
                            } else {
                                fC2 = 0.0f;
                            }
                        }
                        jB5 = e6h.b(j4);
                        if (f6h.a(jB5, 4294967296L)) {
                            fC3 = w04Var6.W0(j4);
                        } else if (f6h.a(jB5, j5)) {
                            fC3 = e6h.c(j4) * f;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                } else {
                    f = textSize;
                    t3bVar2 = t3bVar;
                }
                arrayList = new ArrayList(list5.size());
                size2 = list5.size();
                while (i5 < size2) {
                    a40Var3 = (a40) list5.get(i5);
                    obj5 = a40Var3.a;
                    if (obj5 instanceof f2g) {
                        f2gVar4 = (f2g) obj5;
                        if (f2gVar4.g == null || f2gVar4.e != null || f2gVar4.d != null || ((f2g) obj5).f != null) {
                            arrayList.add(a40Var3);
                        }
                    }
                }
                gn5Var = f2gVar.g;
                if (gn5Var != null && f2gVar.e == null && f2gVar.d == null && f2gVar.f == null) {
                    f2gVar2 = null;
                } else {
                    f2gVar2 = new f2g(0L, 0L, f2gVar.d, f2gVar.e, f2gVar.f, gn5Var, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65475);
                }
                n20Var = new n20(spannableString, cwVar, (byte) 7);
                if (arrayList.size() > 1) {
                    size3 = arrayList.size();
                    i6 = size3 << 1;
                    iArr = new int[i6];
                    size4 = arrayList.size();
                    while (i7 < size4) {
                        a40 a40Var8 = (a40) arrayList.get(i7);
                        iArr[i7] = a40Var8.b;
                        iArr[i7 + size3] = a40Var8.c;
                    }
                    if (i6 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i6 == 0) {
                        vbd.m("Array is empty.");
                        throw null;
                    }
                    i8 = iArr[0];
                    i9 = 0;
                    while (i9 < i6) {
                        i10 = iArr[i9];
                        if (i10 == i8) {
                            arrayList2 = arrayList;
                            f2gVar3 = f2gVar2;
                        } else {
                            size5 = arrayList.size();
                            f2gVarD = f2gVar2;
                            i11 = 0;
                            while (i11 < size5) {
                                a40 a40Var9 = (a40) arrayList.get(i11);
                                ArrayList arrayList5 = arrayList;
                                i12 = a40Var9.b;
                                f2g f2gVar9 = f2gVar2;
                                i13 = a40Var9.c;
                                if (i12 == i13 && c40.b(i8, i10, i12, i13)) {
                                    f2g f2gVar10 = (f2g) a40Var9.a;
                                    f2gVarD = f2gVarD != null ? f2gVarD.d(f2gVar10) : f2gVar10;
                                }
                                i11++;
                                arrayList = arrayList5;
                                f2gVar2 = f2gVar9;
                            }
                            arrayList2 = arrayList;
                            f2gVar3 = f2gVar2;
                            if (f2gVarD != null) {
                                n20Var.g(f2gVarD, Integer.valueOf(i8), Integer.valueOf(i10));
                            }
                            i8 = i10;
                        }
                        i9++;
                        arrayList = arrayList2;
                        f2gVar2 = f2gVar3;
                    }
                } else if (!arrayList.isEmpty()) {
                    f2g f2gVar11 = (f2g) ((a40) arrayList.get(0)).a;
                    n20Var.g(f2gVar2 != null ? f2gVar2.d(f2gVar11) : f2gVar11, Integer.valueOf(((a40) arrayList.get(0)).b), Integer.valueOf(((a40) arrayList.get(0)).c));
                }
                size6 = list5.size();
                i14 = 0;
                z8 = false;
                while (i14 < size6) {
                    a40Var2 = (a40) list5.get(i14);
                    obj4 = a40Var2.a;
                    if (obj4 instanceof f2g) {
                        i25 = a40Var2.b;
                        int i317 = a40Var2.c;
                        if (i25 >= 0 || i25 >= spannableString.length() || i317 <= i25 || i317 > spannableString.length()) {
                            size6 = size6;
                            i14 = i14;
                            w04Var5 = w04Var6;
                        } else {
                            f2g f2gVar12 = (f2g) obj4;
                            long j9 = f2gVar12.i;
                            ge1 ge1Var3 = f2gVar12.j;
                            e4h e4hVar2 = f2gVar12.b;
                            if (ge1Var3 != null) {
                                float f6 = ge1Var3.a;
                                if (Math.abs(f6) <= Float.MAX_VALUE && f6 != 0.0f) {
                                    spannableString.setSpan(new he1(f6), i25, i317, 33);
                                }
                            }
                            leg.S0(spannableString, e4hVar2.b(), i25, i317);
                            xo1 xo1VarC = e4hVar2.c();
                            float fA = e4hVar2.a();
                            if (xo1VarC != null) {
                                if (xo1VarC instanceof h1g) {
                                    leg.S0(spannableString, ((h1g) xo1VarC).a, i25, i317);
                                } else {
                                    spannableString.setSpan(new rie((pie) xo1VarC, fA), i25, i317, 33);
                                }
                            }
                            j0h j0hVar = f2gVar12.n;
                            if (j0hVar != null) {
                                int i43 = j0hVar.a;
                                spannableString.setSpan(new k0h((i43 | 1) == i43, (i43 | 2) == i43), i25, i317, 33);
                            }
                            w04 w04Var7 = w04Var6;
                            leg.T0(spannableString, f2gVar12.c, w04Var7, i25, i317);
                            w04Var5 = w04Var7;
                            String str5 = f2gVar12.h;
                            if (str5 != null) {
                                i26 = 33;
                                spannableString.setSpan(new jn5(str5, (byte) 0), i25, i317, 33);
                            } else {
                                i26 = 33;
                            }
                            f4h f4hVar2 = f2gVar12.k;
                            if (f4hVar2 != null) {
                                spannableString.setSpan(new ScaleXSpan(f4hVar2.a), i25, i317, i26);
                                spannableString.setSpan(new buf(f4hVar2.b), i25, i317, i26);
                            }
                            pd8 pd8Var6 = f2gVar12.l;
                            if (pd8Var6 != null) {
                                spannableString.setSpan(ck7.J(pd8Var6), i25, i317, i26);
                            }
                            long j10 = f2gVar12.m;
                            if (j10 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(rn3.Y(j10)), i25, i317, 33);
                            }
                            wie wieVar = f2gVar12.o;
                            if (wieVar != null) {
                                long j11 = wieVar.b;
                                int iY = rn3.Y(wieVar.a);
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L));
                                float f7 = wieVar.c;
                                i27 = 33;
                                spannableString.setSpan(new yie(fIntBitsToFloat, fIntBitsToFloat2, f7 == 0.0f ? Float.MIN_VALUE : f7, iY), i25, i317, 33);
                            } else {
                                i27 = 33;
                            }
                            qh4 qh4Var = f2gVar12.q;
                            if (qh4Var != null) {
                                spannableString.setSpan(new rh4(qh4Var), i25, i317, i27);
                            }
                            if (f6h.a(e6h.b(j9), 4294967296L) || f6h.a(e6h.b(j9), 8589934592L)) {
                                z8 = true;
                            }
                        }
                    } else {
                        size6 = size6;
                        i14 = i14;
                        w04Var5 = w04Var6;
                    }
                    i14++;
                    w04Var6 = w04Var5;
                    size6 = size6;
                }
                w04Var2 = w04Var6;
                if (z8) {
                    size9 = list5.size();
                    i23 = 0;
                    while (i23 < size9) {
                        a40Var = (a40) list5.get(i23);
                        x30Var = (x30) a40Var.a;
                        if (x30Var instanceof f2g) {
                            i24 = a40Var.b;
                            int i44 = a40Var.c;
                            if (i24 >= 0 || i24 >= spannableString.length() || i44 <= i24 || i44 > spannableString.length()) {
                                list4 = list7;
                            } else {
                                long j12 = ((f2g) x30Var).i;
                                long jB7 = e6h.b(j12);
                                list4 = list7;
                                Object oq7Var = f6h.a(jB7, 4294967296L) ? new oq7(w04Var2.W0(j12)) : f6h.a(jB7, 8589934592L) ? new nq7(e6h.c(j12)) : null;
                                if (oq7Var != null) {
                                    spannableString.setSpan(oq7Var, i24, i44, 33);
                                }
                            }
                        } else {
                            list4 = list7;
                        }
                        i23++;
                        list7 = list4;
                    }
                }
                list3 = list7;
                h4hVar2 = t3bVar2.e;
                if (h4hVar2 != null) {
                    j2 = h4hVar2.a;
                    jB3 = e6h.b(j2);
                    if (f6h.a(jB3, 4294967296L)) {
                        fC = w04Var2.W0(j2);
                    } else if (f6h.a(jB3, 8589934592L)) {
                        fC = e6h.c(j2) * f;
                    } else {
                        fC = 0.0f;
                    }
                    f2 = fC;
                } else {
                    f2 = 0.0f;
                }
                size7 = list5.size();
                i15 = 0;
                while (i15 < size7) {
                    a40 a40Var10 = (a40) list5.get(i15);
                    obj3 = a40Var10.a;
                    if (obj3 instanceof gq1) {
                        gq1Var = (gq1) obj3;
                    } else {
                        gq1Var = null;
                    }
                    if (gq1Var != null) {
                        f3 = f;
                        fP0 = leg.P0(gq1Var.c(), f3, w04Var2);
                        float fP3 = leg.P0(gq1Var.a(), f3, w04Var2);
                        float fP4 = leg.P0(gq1Var.b(), f3, w04Var2);
                        if (Float.isNaN(fP0) && !Float.isNaN(fP3) && !Float.isNaN(fP4)) {
                            w04 w04Var8 = w04Var2;
                            hi3 hi3Var = new hi3(dg2.b, fP0, fP3, fP4, null, Float.NaN, zb5.a, w04Var8, f2);
                            w04Var4 = w04Var8;
                            spannableString.setSpan(hi3Var, a40Var10.b, a40Var10.c, 33);
                        }
                        i15++;
                        f = f3;
                        w04Var2 = w04Var4;
                    } else {
                        f3 = f;
                    }
                    w04Var4 = w04Var2;
                    i15++;
                    f = f3;
                    w04Var2 = w04Var4;
                }
                w04Var3 = w04Var2;
                size8 = list3.size();
                while (i16 < size8) {
                    a40 a40Var11 = (a40) list3.get(i16);
                    oib oibVar2 = (oib) a40Var11.a;
                    int i45 = a40Var11.b;
                    int i46 = a40Var11.c;
                    while (i17 < r6) {
                        spannableString.removeSpan((pki) obj8);
                    }
                    float fC6 = e6h.c(oibVar2.b());
                    jB = e6h.b(oibVar2.b());
                    if (f6h.a(jB, 4294967296L)) {
                        j = 8589934592L;
                        i18 = 0;
                    } else {
                        j = 8589934592L;
                        if (f6h.a(jB, 8589934592L)) {
                            i18 = 1;
                        } else {
                            i18 = 2;
                        }
                    }
                    float fC7 = e6h.c(oibVar2.a());
                    jB2 = e6h.b(oibVar2.a());
                    if (f6h.a(jB2, 4294967296L)) {
                        i19 = 1;
                        i20 = 0;
                    } else {
                        zA = f6h.a(jB2, j);
                        i19 = 1;
                        if (zA) {
                            i20 = 1;
                        } else {
                            i20 = 2;
                        }
                    }
                    if (dbb.z(i19, i19)) {
                        i22 = 0;
                    } else if (dbb.z(i19, 2)) {
                        i22 = i19;
                    } else if (dbb.z(i19, 3)) {
                        i22 = 2;
                    } else {
                        i21 = 4;
                        if (dbb.z(i19, 4)) {
                            i22 = 3;
                        } else if (dbb.z(i19, 5)) {
                            i21 = 6;
                            if (dbb.z(i19, 6)) {
                                i22 = 5;
                            } else {
                                if (!dbb.z(i19, 7)) {
                                    ds.r("Invalid PlaceholderVerticalAlign");
                                    throw null;
                                }
                                i22 = i21;
                            }
                        } else {
                            i22 = i21;
                        }
                    }
                    pib pibVar2 = new pib(fC6, i18, fC7, i20, w04Var3, i22);
                    w04Var3 = w04Var3;
                    spannableString.setSpan(pibVar2, i45, i46, 33);
                }
                dwVar = this;
                charSequence2 = spannableString;
            } else {
                float fQ1 = leg.Q0(t3bVar.d, textSize, w04Var6);
                if (!Float.isNaN(fQ1)) {
                    spannableString.setSpan(new uu7(fQ1), 0, spannableString.length(), 33);
                }
            }
            i2 = 0;
            h4hVar = t3bVar.e;
            if (h4hVar != null) {
                j3 = h4hVar.a;
                j4 = h4hVar.b;
                if (!e6h.a(j3, qt.D(i2))) {
                    jB4 = e6h.b(j3);
                    f = textSize;
                    if (f6h.a(jB4, 4294967296L)) {
                        fC2 = w04Var6.W0(j3);
                        t3bVar2 = t3bVar;
                        j5 = 8589934592L;
                    } else {
                        t3bVar2 = t3bVar;
                        j5 = 8589934592L;
                        if (f6h.a(jB4, 8589934592L)) {
                            fC2 = e6h.c(j3) * f;
                        } else {
                            fC2 = 0.0f;
                        }
                    }
                    jB5 = e6h.b(j4);
                    if (f6h.a(jB5, 4294967296L)) {
                        fC3 = w04Var6.W0(j4);
                    } else if (f6h.a(jB5, j5)) {
                        fC3 = e6h.c(j4) * f;
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                } else {
                    jB4 = e6h.b(j3);
                    f = textSize;
                    if (f6h.a(jB4, 4294967296L)) {
                        fC2 = w04Var6.W0(j3);
                        t3bVar2 = t3bVar;
                        j5 = 8589934592L;
                    } else {
                        t3bVar2 = t3bVar;
                        j5 = 8589934592L;
                        if (f6h.a(jB4, 8589934592L)) {
                            fC2 = e6h.c(j3) * f;
                        } else {
                            fC2 = 0.0f;
                        }
                    }
                    jB5 = e6h.b(j4);
                    if (f6h.a(jB5, 4294967296L)) {
                        fC3 = w04Var6.W0(j4);
                    } else if (f6h.a(jB5, j5)) {
                        fC3 = e6h.c(j4) * f;
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                }
            } else {
                f = textSize;
                t3bVar2 = t3bVar;
            }
            arrayList = new ArrayList(list5.size());
            size2 = list5.size();
            while (i5 < size2) {
                a40Var3 = (a40) list5.get(i5);
                obj5 = a40Var3.a;
                if (obj5 instanceof f2g) {
                    f2gVar4 = (f2g) obj5;
                    if (f2gVar4.g == null) {
                        arrayList.add(a40Var3);
                    } else {
                        arrayList.add(a40Var3);
                    }
                }
            }
            gn5Var = f2gVar.g;
            if (gn5Var != null) {
                f2gVar2 = new f2g(0L, 0L, f2gVar.d, f2gVar.e, f2gVar.f, gn5Var, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65475);
            } else {
                f2gVar2 = new f2g(0L, 0L, f2gVar.d, f2gVar.e, f2gVar.f, gn5Var, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65475);
            }
            n20Var = new n20(spannableString, cwVar, (byte) 7);
            if (arrayList.size() > 1) {
                size3 = arrayList.size();
                i6 = size3 << 1;
                iArr = new int[i6];
                size4 = arrayList.size();
                while (i7 < size4) {
                    a40 a40Var12 = (a40) arrayList.get(i7);
                    iArr[i7] = a40Var12.b;
                    iArr[i7 + size3] = a40Var12.c;
                }
                if (i6 > 1) {
                    Arrays.sort(iArr);
                }
                if (i6 == 0) {
                    vbd.m("Array is empty.");
                    throw null;
                }
                i8 = iArr[0];
                i9 = 0;
                while (i9 < i6) {
                    i10 = iArr[i9];
                    if (i10 == i8) {
                        arrayList2 = arrayList;
                        f2gVar3 = f2gVar2;
                    } else {
                        size5 = arrayList.size();
                        f2gVarD = f2gVar2;
                        i11 = 0;
                        while (i11 < size5) {
                            a40 a40Var13 = (a40) arrayList.get(i11);
                            ArrayList arrayList6 = arrayList;
                            i12 = a40Var13.b;
                            f2g f2gVar13 = f2gVar2;
                            i13 = a40Var13.c;
                            if (i12 == i13) {
                            }
                            i11++;
                            arrayList = arrayList6;
                            f2gVar2 = f2gVar13;
                        }
                        arrayList2 = arrayList;
                        f2gVar3 = f2gVar2;
                        if (f2gVarD != null) {
                            n20Var.g(f2gVarD, Integer.valueOf(i8), Integer.valueOf(i10));
                        }
                        i8 = i10;
                    }
                    i9++;
                    arrayList = arrayList2;
                    f2gVar2 = f2gVar3;
                }
            } else if (!arrayList.isEmpty()) {
                f2g f2gVar14 = (f2g) ((a40) arrayList.get(0)).a;
                n20Var.g(f2gVar2 != null ? f2gVar2.d(f2gVar14) : f2gVar14, Integer.valueOf(((a40) arrayList.get(0)).b), Integer.valueOf(((a40) arrayList.get(0)).c));
            }
            size6 = list5.size();
            i14 = 0;
            z8 = false;
            while (i14 < size6) {
                a40Var2 = (a40) list5.get(i14);
                obj4 = a40Var2.a;
                if (obj4 instanceof f2g) {
                    i25 = a40Var2.b;
                    int i318 = a40Var2.c;
                    if (i25 >= 0) {
                        size6 = size6;
                        i14 = i14;
                        w04Var5 = w04Var6;
                    } else {
                        size6 = size6;
                        i14 = i14;
                        w04Var5 = w04Var6;
                    }
                } else {
                    size6 = size6;
                    i14 = i14;
                    w04Var5 = w04Var6;
                }
                i14++;
                w04Var6 = w04Var5;
                size6 = size6;
            }
            w04Var2 = w04Var6;
            if (z8) {
                size9 = list5.size();
                i23 = 0;
                while (i23 < size9) {
                    a40Var = (a40) list5.get(i23);
                    x30Var = (x30) a40Var.a;
                    if (x30Var instanceof f2g) {
                        i24 = a40Var.b;
                        int i47 = a40Var.c;
                        if (i24 >= 0) {
                            list4 = list7;
                        } else {
                            list4 = list7;
                        }
                    } else {
                        list4 = list7;
                    }
                    i23++;
                    list7 = list4;
                }
            }
            list3 = list7;
            h4hVar2 = t3bVar2.e;
            if (h4hVar2 != null) {
                j2 = h4hVar2.a;
                jB3 = e6h.b(j2);
                if (f6h.a(jB3, 4294967296L)) {
                    fC = w04Var2.W0(j2);
                } else if (f6h.a(jB3, 8589934592L)) {
                    fC = e6h.c(j2) * f;
                } else {
                    fC = 0.0f;
                }
                f2 = fC;
            } else {
                f2 = 0.0f;
            }
            size7 = list5.size();
            i15 = 0;
            while (i15 < size7) {
                a40 a40Var14 = (a40) list5.get(i15);
                obj3 = a40Var14.a;
                if (obj3 instanceof gq1) {
                    gq1Var = (gq1) obj3;
                } else {
                    gq1Var = null;
                }
                if (gq1Var != null) {
                    f3 = f;
                    fP0 = leg.P0(gq1Var.c(), f3, w04Var2);
                    float fP5 = leg.P0(gq1Var.a(), f3, w04Var2);
                    float fP6 = leg.P0(gq1Var.b(), f3, w04Var2);
                    if (Float.isNaN(fP0)) {
                    }
                    i15++;
                    f = f3;
                    w04Var2 = w04Var4;
                } else {
                    f3 = f;
                }
                w04Var4 = w04Var2;
                i15++;
                f = f3;
                w04Var2 = w04Var4;
            }
            w04Var3 = w04Var2;
            size8 = list3.size();
            while (i16 < size8) {
                a40 a40Var15 = (a40) list3.get(i16);
                oib oibVar3 = (oib) a40Var15.a;
                int i48 = a40Var15.b;
                int i49 = a40Var15.c;
                while (i17 < r6) {
                    spannableString.removeSpan((pki) obj8);
                }
                float fC8 = e6h.c(oibVar3.b());
                jB = e6h.b(oibVar3.b());
                if (f6h.a(jB, 4294967296L)) {
                    j = 8589934592L;
                    i18 = 0;
                } else {
                    j = 8589934592L;
                    if (f6h.a(jB, 8589934592L)) {
                        i18 = 1;
                    } else {
                        i18 = 2;
                    }
                }
                float fC9 = e6h.c(oibVar3.a());
                jB2 = e6h.b(oibVar3.a());
                if (f6h.a(jB2, 4294967296L)) {
                    i19 = 1;
                    i20 = 0;
                } else {
                    zA = f6h.a(jB2, j);
                    i19 = 1;
                    if (zA) {
                        i20 = 1;
                    } else {
                        i20 = 2;
                    }
                }
                if (dbb.z(i19, i19)) {
                    i22 = 0;
                } else if (dbb.z(i19, 2)) {
                    i22 = i19;
                } else if (dbb.z(i19, 3)) {
                    i22 = 2;
                } else {
                    i21 = 4;
                    if (dbb.z(i19, 4)) {
                        i22 = 3;
                    } else if (dbb.z(i19, 5)) {
                        i21 = 6;
                        if (dbb.z(i19, 6)) {
                            i22 = 5;
                        } else {
                            if (!dbb.z(i19, 7)) {
                                ds.r("Invalid PlaceholderVerticalAlign");
                                throw null;
                            }
                            i22 = i21;
                        }
                    } else {
                        i22 = i21;
                    }
                }
                pib pibVar3 = new pib(fC8, i18, fC9, i20, w04Var3, i22);
                w04Var3 = w04Var3;
                spannableString.setSpan(pibVar3, i48, i49, 33);
            }
            dwVar = this;
            charSequence2 = spannableString;
        }
        dwVar.B = charSequence2;
        dwVar.C = new lh7(charSequence2, dwVar.A, dwVar.F);
    }

    public final boolean a() {
        w1 w1Var = this.D;
        if (w1Var != null ? w1Var.j0() : false) {
            return true;
        }
        if (!this.E && leg.r0(this.t)) {
            vgl vglVar = no4.a;
            vgl vglVar2 = no4.a;
            d5g d5gVarP = (d5g) vglVar2.t;
            if (d5gVarP == null) {
                if (io4.d()) {
                    d5gVarP = vglVar2.p();
                    vglVar2.t = d5gVarP;
                } else {
                    d5gVarP = wpa.y0;
                }
            }
            if (((Boolean) d5gVarP.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final float b() {
        lh7 lh7Var = this.C;
        float f = lh7Var.e;
        TextPaint textPaint = lh7Var.b;
        if (!Float.isNaN(f)) {
            return lh7Var.e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = lh7Var.a;
        lineInstance.setText(new d52(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, qgl.b);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new u47(i, next, 1));
            } else {
                u47 u47Var = (u47) priorityQueue.peek();
                if (u47Var != null && u47Var.t - u47Var.q < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new u47(i, next, 1));
                }
            }
            i = next;
        }
        float desiredWidth = 0.0f;
        if (!priorityQueue.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                w46.b();
                return 0.0f;
            }
            u47 u47Var2 = (u47) it.next();
            desiredWidth = Layout.getDesiredWidth(lh7Var.b(), u47Var2.q, u47Var2.t, textPaint);
            while (it.hasNext()) {
                u47 u47Var3 = (u47) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(lh7Var.b(), u47Var3.q, u47Var3.t, textPaint));
            }
        }
        lh7Var.e = desiredWidth;
        return desiredWidth;
    }
}
