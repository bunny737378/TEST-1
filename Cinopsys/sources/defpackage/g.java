package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.icu.text.DateTimePatternGenerator;
import android.icu.text.NumberFormat;
import android.icu.text.SimpleDateFormat;
import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import android.icu.util.ULocale;
import android.media.Image;
import android.media.ImageReader;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.Surface;
import j$.time.LocalDateTime;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements kyg, x0h, kn1, xb3, x04, q86, sg7, kka, wfd, yfd, agd {
    public final /* synthetic */ byte q;
    public static final g t = new g(0);
    public static final g u = new g(1);
    public static final g v = new g(2);
    public static final g w = new g(3);
    public static final g x = new g(4);
    public static final g y = new g(5);
    public static final g z = new g(6);
    public static final g A = new g(7);
    public static final g B = new g(8);
    public static final z4 C = new z4(14);
    public static final /* synthetic */ g D = new g(11);
    public static final g E = new g(12);
    public static final g F = new g(13);
    public static final g G = new g(14);
    public static final g H = new g(15);
    public static final b1d I = new b1d(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
    public static final g J = new g(17);
    public static final g K = new g(18);
    public static final g L = new g(19);
    public static final g M = new g(20);
    public static final g N = new g(21);
    public static final g O = new g(22);
    public static final g P = new g(23);
    public static final g Q = new g(24);
    public static final g R = new g(25);
    public static final g S = new g(26);
    public static final g T = new g(27);
    public static final g U = new g(28);
    public static final g V = new g(29);

    public /* synthetic */ g(byte b) {
        this.q = b;
    }

    public static if9 A(cgh cghVar) {
        String strValueOf = String.valueOf(cghVar.a);
        String str = cghVar.b;
        String str2 = cghVar.e;
        return new if9(Integer.valueOf(cghVar.a), strValueOf, str, null, str2 != null ? "https://image.tmdb.org/t/p/w185".concat(str2) : null, cghVar.c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    public static List B(List list) {
        String strB0;
        myi myiVar;
        Object acdVar;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((snh) obj).a()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            snh snhVar = (snh) arrayList.get(i);
            Object ai9Var = null;
            String strP = snhVar.a() ? bjb.p("https://www.youtube.com/watch?v=", snhVar.c) : null;
            if (strP != null) {
                String str = snhVar.e;
                if (str != null) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    strB0 = edg.B0(lowerCase, " ", "_", false);
                } else {
                    strB0 = null;
                }
                if (strB0 != null) {
                    switch (strB0) {
                        case "trailer":
                            myiVar = myi.q;
                            break;
                        case "teaser":
                            myiVar = myi.v;
                            break;
                        case "featurette":
                            myiVar = myi.u;
                            break;
                        case "clip":
                            myiVar = myi.t;
                            break;
                        case "behind_the_scenes":
                            myiVar = myi.w;
                            break;
                        default:
                            myiVar = myi.x;
                            break;
                    }
                } else {
                    myiVar = myi.x;
                }
                myi myiVar2 = myiVar;
                String str2 = snhVar.b;
                String str3 = snhVar.j;
                if (str3 != null) {
                    try {
                        o37 o37Var = o37.u;
                        acdVar = rn3.J(str3);
                    } catch (Throwable th) {
                        acdVar = new acd(th);
                    }
                    ai9Var = (o37) (acdVar instanceof acd ? null : acdVar);
                }
                ai9Var = new ai9(strP, myiVar2, str2, ai9Var, snhVar.g, snhVar.h, snhVar.f);
            }
            if (ai9Var != null) {
                arrayList2.add(ai9Var);
            }
            i = i2;
        }
        return ql2.n1(arrayList2, new s7(new n75((byte) 28), (byte) 14));
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0300  */
    /* JADX WARN: Code duplicated, block: B:223:0x0509  */
    /* JADX WARN: Code duplicated, block: B:227:0x0515 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:228:0x0517  */
    /* JADX WARN: Code duplicated, block: B:231:0x052e  */
    /* JADX WARN: Code duplicated, block: B:232:0x053b  */
    /* JADX WARN: Code duplicated, block: B:234:0x0545  */
    /* JADX WARN: Code duplicated, block: B:235:0x054f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0553  */
    /* JADX WARN: Code duplicated, block: B:240:0x0569  */
    /* JADX WARN: Code duplicated, block: B:243:0x0580  */
    /* JADX WARN: Code duplicated, block: B:245:0x0583  */
    /* JADX WARN: Code duplicated, block: B:246:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:250:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:251:0x05be  */
    /* JADX WARN: Code duplicated, block: B:253:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:254:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:257:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:261:0x0602  */
    /* JADX WARN: Code duplicated, block: B:264:0x060f  */
    /* JADX WARN: Code duplicated, block: B:265:0x0612  */
    /* JADX WARN: Code duplicated, block: B:267:0x0615  */
    /* JADX WARN: Code duplicated, block: B:268:0x062f  */
    /* JADX WARN: Code duplicated, block: B:271:0x0639  */
    /* JADX WARN: Code duplicated, block: B:272:0x063b  */
    /* JADX WARN: Code duplicated, block: B:279:0x065a  */
    /* JADX WARN: Code duplicated, block: B:283:0x066d  */
    /* JADX WARN: Code duplicated, block: B:286:0x067d  */
    /* JADX WARN: Code duplicated, block: B:288:0x068d  */
    /* JADX WARN: Code duplicated, block: B:293:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:295:0x06df  */
    /* JADX WARN: Code duplicated, block: B:300:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:302:0x0704  */
    /* JADX WARN: Code duplicated, block: B:304:0x070a  */
    /* JADX WARN: Code duplicated, block: B:305:0x0710  */
    /* JADX WARN: Code duplicated, block: B:307:0x0718  */
    /* JADX WARN: Code duplicated, block: B:309:0x071f  */
    /* JADX WARN: Code duplicated, block: B:311:0x072a  */
    /* JADX WARN: Code duplicated, block: B:313:0x073a  */
    /* JADX WARN: Code duplicated, block: B:319:0x0749  */
    /* JADX WARN: Code duplicated, block: B:323:0x0768  */
    /* JADX WARN: Code duplicated, block: B:325:0x0772  */
    /* JADX WARN: Code duplicated, block: B:327:0x077a  */
    /* JADX WARN: Code duplicated, block: B:329:0x077e  */
    /* JADX WARN: Code duplicated, block: B:330:0x0780  */
    /* JADX WARN: Code duplicated, block: B:333:0x0786  */
    /* JADX WARN: Code duplicated, block: B:336:0x0795  */
    /* JADX WARN: Code duplicated, block: B:338:0x079f  */
    /* JADX WARN: Code duplicated, block: B:344:0x07be  */
    /* JADX WARN: Code duplicated, block: B:346:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:349:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:351:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:353:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:354:0x080e  */
    /* JADX WARN: Code duplicated, block: B:358:0x084f A[LOOP:32: B:356:0x0848->B:358:0x084f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:361:0x087b  */
    /* JADX WARN: Code duplicated, block: B:362:0x087d  */
    /* JADX WARN: Code duplicated, block: B:365:0x088c  */
    /* JADX WARN: Code duplicated, block: B:366:0x088f  */
    /* JADX WARN: Code duplicated, block: B:369:0x08bd  */
    /* JADX WARN: Code duplicated, block: B:370:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:373:0x08d8 A[LOOP:33: B:371:0x08d2->B:373:0x08d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:377:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:378:0x0903  */
    /* JADX WARN: Code duplicated, block: B:380:0x0911  */
    /* JADX WARN: Code duplicated, block: B:384:0x0928  */
    /* JADX WARN: Code duplicated, block: B:385:0x092a  */
    /* JADX WARN: Code duplicated, block: B:387:0x092d  */
    /* JADX WARN: Code duplicated, block: B:388:0x0936  */
    /* JADX WARN: Code duplicated, block: B:390:0x0944  */
    /* JADX WARN: Code duplicated, block: B:392:0x094c  */
    /* JADX WARN: Code duplicated, block: B:393:0x094f  */
    /* JADX WARN: Code duplicated, block: B:396:0x096b  */
    /* JADX WARN: Code duplicated, block: B:397:0x096e  */
    /* JADX WARN: Code duplicated, block: B:403:0x098b  */
    /* JADX WARN: Code duplicated, block: B:405:0x0995  */
    /* JADX WARN: Code duplicated, block: B:407:0x099b  */
    /* JADX WARN: Code duplicated, block: B:413:0x09c3 A[LOOP:23: B:412:0x09c1->B:413:0x09c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:416:0x0a01 A[LOOP:24: B:415:0x09ff->B:416:0x0a01, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:419:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:421:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:426:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:433:0x0a6f A[EDGE_INSN: B:433:0x0a6f->B:434:0x0a70 BREAK  A[LOOP:10: B:429:0x0a5e->B:588:?]] */
    /* JADX WARN: Code duplicated, block: B:436:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:437:0x0a7a  */
    /* JADX WARN: Code duplicated, block: B:439:0x0a82 A[LOOP:18: B:438:0x0a80->B:439:0x0a82, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:442:0x0a96 A[LOOP:19: B:441:0x0a94->B:442:0x0a96, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:445:0x0af7 A[LOOP:20: B:444:0x0af5->B:445:0x0af7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:448:0x0b33  */
    /* JADX WARN: Code duplicated, block: B:450:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:451:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:454:0x0b53  */
    /* JADX WARN: Code duplicated, block: B:456:0x0b56  */
    /* JADX WARN: Code duplicated, block: B:457:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:460:0x0b7f A[LOOP:21: B:459:0x0b7d->B:460:0x0b7f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:464:0x0bba  */
    /* JADX WARN: Code duplicated, block: B:465:0x0bbc  */
    /* JADX WARN: Code duplicated, block: B:467:0x0bc4  */
    /* JADX WARN: Code duplicated, block: B:469:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:471:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:472:0x0bec  */
    /* JADX WARN: Code duplicated, block: B:475:0x0bf5  */
    /* JADX WARN: Code duplicated, block: B:477:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:479:0x0c24  */
    /* JADX WARN: Code duplicated, block: B:482:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:483:0x0c33  */
    /* JADX WARN: Code duplicated, block: B:488:0x0c7b A[LOOP:12: B:486:0x0c75->B:488:0x0c7b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:491:0x0ccd A[LOOP:13: B:490:0x0ccb->B:491:0x0ccd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:494:0x0cfa  */
    /* JADX WARN: Code duplicated, block: B:498:0x0d20  */
    /* JADX WARN: Code duplicated, block: B:502:0x0d41  */
    /* JADX WARN: Code duplicated, block: B:504:0x0d50  */
    /* JADX WARN: Code duplicated, block: B:508:0x0d5f  */
    /* JADX WARN: Code duplicated, block: B:510:0x0d6d  */
    /* JADX WARN: Code duplicated, block: B:514:0x0d86  */
    /* JADX WARN: Code duplicated, block: B:515:0x0d9a  */
    /* JADX WARN: Code duplicated, block: B:517:0x0d9d  */
    /* JADX WARN: Code duplicated, block: B:520:0x0dc1  */
    /* JADX WARN: Code duplicated, block: B:521:0x0dca  */
    /* JADX WARN: Code duplicated, block: B:523:0x0dcd  */
    /* JADX WARN: Code duplicated, block: B:524:0x0dd0  */
    /* JADX WARN: Code duplicated, block: B:527:0x0ddd  */
    /* JADX WARN: Code duplicated, block: B:528:0x0df3  */
    /* JADX WARN: Code duplicated, block: B:530:0x0df6  */
    /* JADX WARN: Code duplicated, block: B:531:0x0df9  */
    /* JADX WARN: Code duplicated, block: B:533:0x0dfd  */
    /* JADX WARN: Code duplicated, block: B:534:0x0e36  */
    /* JADX WARN: Code duplicated, block: B:536:0x0e39  */
    /* JADX WARN: Code duplicated, block: B:537:0x0e3c  */
    /* JADX WARN: Code duplicated, block: B:539:0x0e40  */
    /* JADX WARN: Code duplicated, block: B:540:0x0e55  */
    /* JADX WARN: Code duplicated, block: B:542:0x0e58  */
    /* JADX WARN: Code duplicated, block: B:544:0x0e5f  */
    /* JADX WARN: Code duplicated, block: B:548:0x0e7b A[LOOP:17: B:546:0x0e75->B:548:0x0e7b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:551:0x0ea6  */
    /* JADX WARN: Code duplicated, block: B:553:0x0eac  */
    /* JADX WARN: Code duplicated, block: B:555:0x0eaf  */
    /* JADX WARN: Code duplicated, block: B:556:0x0ec4  */
    /* JADX WARN: Code duplicated, block: B:559:0x0efb A[LOOP:26: B:394:0x0959->B:559:0x0efb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:560:0x0f1a  */
    /* JADX WARN: Code duplicated, block: B:595:0x0d06 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x0cf8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0d53 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x0d71 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x09a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x099e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x0a3f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0973 A[EDGE_INSN: B:619:0x0973->B:400:0x0973 BREAK  A[LOOP:26: B:394:0x0959->B:559:0x0efb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x0693 A[EDGE_INSN: B:620:0x0693->B:290:0x0693 BREAK  A[LOOP:27: B:284:0x0679->B:289:0x0690], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0690 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x06e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x0743 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x07b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x07a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x086f A[EDGE_INSN: B:639:0x086f->B:359:0x086f BREAK  A[LOOP:32: B:356:0x0848->B:358:0x084f], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:539:0x0e40, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v65, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r14v86 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.lang.String, lke] */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r42v5 */
    /* JADX WARN: Type inference failed for: r42v6 */
    /* JADX WARN: Type inference failed for: r46v0, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v67, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r8v127, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public static lke i(rub rubVar, sub subVar, kcg kcgVar) {
        oa8 oa8Var;
        ULocale uLocale;
        boolean z2;
        ?? arrayList;
        ?? r12;
        Object obj;
        uuc uucVar;
        pke pkeVar;
        List listN;
        ?? arrayList2;
        ?? arrayList3;
        String strE;
        int i;
        String str;
        nz1 nz1Var;
        gz1 gz1Var;
        long j;
        ?? r42;
        tub tubVar;
        String str2;
        String str3;
        String str4;
        Integer numValueOf;
        int i2;
        String strC;
        String strE2;
        String strA;
        int i3;
        String str5;
        List listQ1;
        mx6 mx6VarH0;
        mx6 mx6VarH1;
        mx6 mx6VarH2;
        Integer num;
        String str6;
        ?? r1;
        String strA2;
        ArrayList arrayList4;
        int i4;
        String str7;
        mx6 mx6Var;
        mx6 mx6Var2;
        hke hkeVar;
        String str8;
        List listQ2;
        List list;
        t47 t47Var;
        int iNextInt;
        int i5;
        int i6;
        int iNextInt2;
        int i7;
        ArrayList arrayList5;
        Iterator it;
        int i8;
        ArrayList arrayListF1;
        int size;
        ULocale uLocale2;
        int i9;
        int i10;
        ArrayList arrayList6;
        int size2;
        int i11;
        ArrayList arrayList7;
        mx6 mx6Var3;
        int size3;
        int i12;
        ike ikeVar;
        String str9;
        Iterator it2;
        Object next;
        int i13;
        ArrayList arrayList8;
        int size4;
        int i14;
        int i15;
        int size5;
        int i16;
        int i17;
        ike ikeVar2;
        int i18;
        int size6;
        int iB;
        int i19;
        Integer numValueOf2;
        String strC2;
        Integer numValueOf3;
        String strC3;
        ArrayList arrayList9;
        int size7;
        int i20;
        tke tkeVar;
        es9 es9Var;
        int i21;
        bz1 bz1Var;
        nz1 nz1Var2;
        jke jkeVar;
        pw7 pw7VarW;
        ArrayList arrayList10;
        pke pkeVar2;
        int size8;
        int i22;
        gke gkeVar;
        int i23;
        String strP;
        String str10;
        String strY;
        String str11;
        String str12;
        String str13;
        String strD;
        String str14;
        ArrayList arrayList11;
        int size9;
        Integer numValueOf4;
        String strC4;
        String str15;
        String strM;
        pke pkeVar3;
        Map map;
        ea8 ea8Var;
        int iA;
        int firstDayOfWeek;
        int i24;
        ArrayList arrayList12;
        int i25;
        ea8 ea8VarZ;
        Iterator it3;
        int i26;
        ArrayList arrayList13;
        int i27;
        int i28;
        ArrayList arrayList14;
        int size10;
        int i29;
        String str16;
        ea8 ea8VarI;
        cs9 cs9Var;
        boolean z3;
        String str17;
        boolean z4;
        Object obj2;
        ArrayList arrayList15;
        ArrayList arrayList16;
        int size11;
        int i30;
        List listM1;
        ArrayList arrayList17;
        Iterator it4;
        ArrayList arrayList18;
        int i31;
        int size12;
        int i32;
        u47 u47Var;
        int i33;
        int i34;
        String strC5;
        ArrayList arrayList19;
        Iterator it5;
        t47 t47Var2;
        boolean z5;
        int i35;
        List listO;
        Integer numValueOf5;
        int iT0;
        ArrayList arrayList20;
        Iterator it6;
        List listN2;
        int i36;
        int i37;
        Object obj3;
        int i38;
        ArrayList arrayList21;
        int i39;
        ArrayList arrayList22;
        int i40;
        Integer num2;
        int i41;
        int iIntValue;
        int size13;
        int i42;
        int i43;
        Object obj4;
        int size14;
        Object obj5;
        String str18;
        gz1 gz1Var2;
        int i44;
        String str19;
        gz1 gz1Var3;
        String str20;
        kb0 kb0Var = subVar.d;
        nz1 nz1Var3 = subVar.c;
        rubVar.getClass();
        oa8 oa8Var2 = rubVar.r;
        String str21 = rubVar.b;
        String str22 = rubVar.c;
        String str23 = rubVar.a;
        List list2 = rubVar.q;
        List list3 = rubVar.h;
        kz1 kz1Var = rubVar.d;
        Integer num3 = rubVar.f;
        h3j h3jVar = rubVar.e;
        boolean z6 = subVar.h;
        bz1 bz1Var2 = subVar.b;
        String str24 = str22;
        ztk ztkVar = kcgVar.b;
        ULocale uLocale3 = (ULocale) ztkVar.t;
        dab dabVar = rubVar.o;
        boolean z7 = dabVar.b;
        boolean z8 = subVar.i;
        mp4 mp4Var = mp4.q;
        if (z8) {
            List list4 = rubVar.p;
            ArrayList arrayList23 = new ArrayList();
            for (Object obj6 : list4) {
                boolean z9 = z6;
                ULocale uLocale4 = uLocale3;
                nlc nlcVar = (nlc) obj6;
                oa8 oa8Var3 = oa8Var2;
                if (nlcVar.b && !nlcVar.d && (str20 = nlcVar.c) != null && !xcg.X0(str20)) {
                    arrayList23.add(obj6);
                }
                z6 = z9;
                uLocale3 = uLocale4;
                oa8Var2 = oa8Var3;
            }
            oa8Var = oa8Var2;
            uLocale = uLocale3;
            z2 = z6;
            ArrayList arrayList24 = new ArrayList();
            int size15 = arrayList23.size();
            int i45 = 0;
            while (i45 < size15) {
                int i46 = size15;
                Object obj7 = arrayList23.get(i45);
                int i47 = i45 + 1;
                ArrayList arrayList25 = arrayList23;
                if (!subVar.j.contains(((nlc) obj7).a)) {
                    arrayList24.add(obj7);
                }
                size15 = i46;
                arrayList23 = arrayList25;
                i45 = i47;
            }
            arrayList = new ArrayList(rl2.t0(arrayList24, 10));
            int size16 = arrayList24.size();
            int i48 = 0;
            while (i48 < size16) {
                Object obj8 = arrayList24.get(i48);
                int i49 = i48 + 1;
                ArrayList arrayList26 = arrayList24;
                nlc nlcVar2 = (nlc) obj8;
                wv0 wv0Var = nlcVar2.a;
                wv0Var.getClass();
                ztk ztkVar2 = ztkVar;
                String str25 = xw0.a(wv0Var).b;
                String str26 = bne.a;
                String str27 = nlcVar2.c;
                str27.getClass();
                arrayList.add(new mke(str25, bne.g(wv0Var, str27), wv0Var.name()));
                size16 = size16;
                arrayList24 = arrayList26;
                i48 = i49;
                ztkVar = ztkVar2;
            }
        } else {
            oa8Var = oa8Var2;
            uLocale = uLocale3;
            z2 = z6;
            arrayList = mp4Var;
        }
        ztk ztkVar3 = ztkVar;
        quc qucVar = rubVar.g;
        if (qucVar == null || z7) {
            qucVar = null;
        }
        if (qucVar == null) {
            r12 = arrayList;
            obj = null;
            uucVar = null;
        } else if (qucVar.b < 10) {
            r12 = arrayList;
            uucVar = null;
            obj = null;
        } else {
            ?? r13 = arrayList;
            obj = null;
            double d = qucVar.c;
            if (d >= 7.0d) {
                uucVar = uuc.q;
                r12 = r13;
            } else if (d >= 5.0d) {
                uucVar = uuc.t;
                r12 = r13;
            } else {
                uucVar = uuc.u;
                r12 = r13;
            }
        }
        boolean zIsEmpty = r12.isEmpty();
        ?? r24 = obj;
        bz1 bz1Var3 = bz1.v;
        uuc uucVar2 = uucVar;
        boolean z10 = !zIsEmpty || bz1Var2 == bz1Var3;
        if (qucVar == null || uucVar2 == null) {
            pkeVar = null;
        } else {
            double d2 = qucVar.c;
            NumberFormat numberFormat = NumberFormat.getInstance(uLocale);
            numberFormat.setMinimumFractionDigits(1);
            numberFormat.setMaximumFractionDigits(1);
            String str28 = numberFormat.format(d2);
            str28.getClass();
            int iOrdinal = uucVar2.ordinal();
            if (iOrdinal == 0) {
                gz1Var3 = gz1.F;
            } else if (iOrdinal == 1) {
                gz1Var3 = gz1.G;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return r24;
                }
                gz1Var3 = gz1.H;
            }
            pkeVar = new pke(str28, kcgVar.e(gz1Var3, new String[0]), r24);
        }
        if (z7) {
            kb0Var = kb0Var;
            pkeVar = pkeVar;
            dabVar = dabVar;
            h3jVar = h3jVar;
            listN = mp4Var;
        } else {
            pke pkeVar4 = !z10 ? pkeVar : null;
            pw7 pw7VarW2 = bn1.w();
            int i50 = h3jVar.d;
            int i51 = h3jVar.g;
            int iIntValue2 = num3 != null ? num3.intValue() : 0;
            if (i50 > 0) {
                String strB = kcgVar.b(i50);
                i44 = 0;
                String strC6 = kcgVar.c(gz1.h0, i50, new String[0]);
                str19 = null;
                pw7VarW2.add(new pke(strB, strC6, null));
            } else {
                i44 = 0;
                str19 = null;
            }
            if (i51 > 0) {
                pw7VarW2.add(new pke(kcgVar.b(i51), kcgVar.c(gz1.i0, i51, new String[i44]), str19));
            }
            if (iIntValue2 >= 3) {
                pw7VarW2.add(new pke(kcgVar.b(iIntValue2), kcgVar.e(gz1.E, new String[i44]), kcgVar.c(gz1.j0, iIntValue2, new String[i44])));
            }
            if (pkeVar4 != null) {
                pw7VarW2.add(pkeVar4);
            }
            listN = bn1.n(pw7VarW2);
        }
        pw7 pw7VarW3 = bn1.w();
        pw7VarW3.add(kcgVar.d(kz1Var));
        if (!r12.isEmpty() && qucVar != null && uucVar2 != null) {
            int iOrdinal2 = uucVar2.ordinal();
            if (iOrdinal2 == 0) {
                gz1Var2 = gz1.J;
            } else if (iOrdinal2 == 1) {
                gz1Var2 = gz1.K;
            } else {
                if (iOrdinal2 != 2) {
                    qp3.c();
                    return null;
                }
                gz1Var2 = gz1.L;
            }
            pw7VarW3.add(kcgVar.e(gz1Var2, new String[0]));
            double d3 = qucVar.c;
            NumberFormat numberFormat2 = NumberFormat.getInstance(uLocale);
            numberFormat2.setMinimumFractionDigits(1);
            numberFormat2.setMaximumFractionDigits(1);
            String str29 = numberFormat2.format(d3);
            str29.getClass();
            pw7VarW3.add(kcgVar.e(gz1.I, str29));
        }
        pw7 pw7VarN = bn1.n(pw7VarW3);
        if (z7) {
            arrayList2 = mp4Var;
        } else {
            Iterator it7 = list3.iterator();
            int i52 = 0;
            while (it7.hasNext()) {
                i52 += ((gw5) it7.next()).c;
            }
            if (i52 != 0) {
                int i53 = bz1Var2 != bz1Var3 ? 3 : 1;
                ArrayList arrayList27 = new ArrayList();
                for (Object obj9 : list3) {
                    if (((gw5) obj9).c >= 2) {
                        arrayList27.add(obj9);
                    }
                }
                List<gw5> listQ3 = ql2.q1(arrayList27, i53);
                arrayList2 = new ArrayList(rl2.t0(listQ3, 10));
                for (gw5 gw5Var : listQ3) {
                    float f = gw5Var.c / i52;
                    String str30 = gw5Var.a;
                    String str31 = NumberFormat.getPercentInstance(uLocale).format(f);
                    str31.getClass();
                    arrayList2.add(new gke(str30, f, str31));
                }
            } else {
                arrayList2 = mp4Var;
            }
        }
        gz1 gz1Var4 = gz1.s0;
        String str32 = "";
        if (z7) {
            arrayList3 = mp4Var;
        } else {
            List<beh> listQ4 = ql2.q1(list2, 5);
            arrayList3 = new ArrayList(rl2.t0(listQ4, 10));
            arrayList2 = arrayList2;
            for (beh behVar : listQ4) {
                String str33 = behVar.c;
                if (str33 == null) {
                    str33 = str32;
                }
                String str34 = behVar.d;
                ?? r28 = arrayList2;
                qwi qwiVarF = kcgVar.f(behVar.g);
                String str35 = str32;
                String strP2 = lra.p(qwiVarF.a, " ", qwiVarF.b);
                if (!behVar.b) {
                    int i54 = behVar.e;
                    strP2 = kcgVar.a(bn1.O(kcgVar.c(gz1Var4, i54, kcgVar.b(i54)), strP2));
                }
                arrayList3.add(new ske(str33, str34, strP2));
                arrayList2 = r28;
                str32 = str35;
            }
        }
        ?? r29 = arrayList2;
        String str36 = str32;
        ?? r14 = !r29.isEmpty() ? r29 : 0;
        if (r14 != 0) {
            ArrayList arrayList28 = new ArrayList(rl2.t0(r14, 10));
            Iterator it8 = r14.iterator();
            while (it8.hasNext()) {
                arrayList28.add(((gke) it8.next()).a);
            }
            ArrayList arrayList29 = new ArrayList(rl2.t0(arrayList28, 10));
            int size17 = arrayList28.size();
            int i55 = 0;
            while (i55 < size17) {
                Object obj10 = arrayList28.get(i55);
                i55++;
                arrayList29.add(ry1.D((String) obj10));
            }
            strE = kcgVar.e(gz1.S, arrayList29.size() <= 1 ? ql2.R0(arrayList29, null, null, null, null, 63) : ql2.R0(ql2.H0(arrayList29), kcgVar.e(gz1.Q, new String[0]), null, null, null, 62) + kcgVar.e(gz1.R, new String[0]) + ql2.S0(arrayList29));
        } else {
            strE = null;
        }
        String str37 = (!z2 || xcg.X0(str23)) ? null : str23;
        boolean z11 = z2 && !(xcg.X0(str23) && str24 == null && (str21 == 0 || xcg.X0(str21)));
        int iOrdinal3 = bz1Var2.ordinal();
        if (iOrdinal3 == 0) {
            i = z11 ? 4 : 5;
        } else if (iOrdinal3 == 1) {
            i = 3;
        } else {
            if (iOrdinal3 != 2) {
                qp3.c();
                return null;
            }
            i = 2;
        }
        int i56 = h3jVar.a;
        qwi qwiVarF2 = dabVar.a.contains(zu5.q) ? kcgVar.f(i56) : null;
        String strQ = cz1.Q(kb0Var);
        boolean z12 = kb0Var == kb0.ARABIC;
        String str38 = subVar.e;
        uy1 uy1Var = subVar.f;
        int i57 = i;
        nz1 nz1Var4 = nz1.q;
        if (uy1Var != null) {
            ?? r43 = arrayList3;
            nz1Var = nz1Var3;
            gz1Var = gz1Var4;
            str = " ";
            if (nz1Var == nz1Var4) {
                j = uy1Var.a;
                r42 = r43;
            } else {
                j = uy1Var.b;
                r42 = r43;
            }
        } else {
            str = " ";
            ?? r44 = arrayList3;
            nz1Var = nz1Var3;
            gz1Var = gz1Var4;
            if (nz1Var == nz1Var4) {
                j = 4287507515L;
                r42 = r44;
            } else {
                j = 4292897146L;
                r42 = r44;
            }
        }
        boolean z13 = uy1Var != null && uy1Var.c;
        boolean z14 = subVar.g;
        long j2 = j;
        tub tubVar2 = subVar.a;
        ?? r46 = r12;
        if (!o(rubVar, bz1Var2).contains(tubVar2)) {
            tubVar2 = null;
        }
        if (tubVar2 == null) {
            tubVar2 = tub.q;
        }
        String str39 = str37 == null ? str36 : str37;
        if (str21 != 0) {
            if (z2 && !xcg.X0(str21)) {
                tubVar = tubVar2;
                str18 = str21;
                if (str18.equalsIgnoreCase(str37)) {
                }
                String strConcat = str18 != null ? "@".concat(str18) : null;
                if (str24 != null || !z2) {
                    str24 = null;
                }
                str2 = subVar.k;
                String strA3 = kcgVar.a(pw7VarN);
                String str40 = strConcat;
                String strE3 = kcgVar.e(gz1.A, new String[0]);
                if (qwiVarF2 != null) {
                    String str41 = qwiVarF2.a;
                    str4 = qwiVarF2.b;
                    str3 = str41;
                } else {
                    str3 = null;
                    str4 = null;
                }
                if (i56 <= 0) {
                    str2 = str2;
                    str39 = str39;
                    z14 = z14;
                    strA = null;
                } else {
                    if (h3jVar.b > 0 || (i3 = h3jVar.c) <= 0) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf((int) ((((long) i3) * 100) / ((long) i56)));
                    }
                    i2 = i56 / 1440;
                    strC = kcgVar.c(gz1.g0, i2, kcgVar.b(i2));
                    if (i2 <= 0) {
                        strC = null;
                    }
                    if (numValueOf != null) {
                        String str42 = NumberFormat.getPercentInstance(uLocale).format(numValueOf.intValue() / 100.0f);
                        str42.getClass();
                        strE2 = kcgVar.e(gz1.D, str42);
                    } else {
                        strE2 = null;
                    }
                    strA = kcgVar.a(ze0.M0(new String[]{strC, strE2}));
                }
                if (qwiVarF2 != null) {
                    str5 = strA;
                } else {
                    str5 = null;
                }
                if (z10 != 0) {
                    listQ1 = ql2.q1(listN, 3);
                } else {
                    listQ1 = listN;
                }
                mx6VarH0 = ayc.h0(listQ1);
                String strC7 = kcgVar.c(gz1.k0, r29.size(), new String[0]);
                mx6VarH1 = ayc.h0(r29);
                mx6VarH2 = ayc.h0(r46);
                int i58 = i56 / 1440;
                List list5 = listN;
                num = num3;
                String strC8 = kcgVar.c(gz1.l0, i58, kcgVar.b(i58));
                if (qwiVarF2 != null || i56 < 1440) {
                    str6 = null;
                } else {
                    str6 = strC8;
                }
                mx6 mx6VarH3 = ayc.h0(r42);
                if (r42.isEmpty()) {
                    r1 = 0;
                } else {
                    r1 = r42;
                }
                if (r1 != 0) {
                    strA2 = kcgVar.a(ze0.M0(new String[]{kcgVar.e(gz1.a0, new String[0]), strE}));
                } else {
                    strA2 = null;
                }
                arrayList4 = rubVar.k;
                i4 = rubVar.l;
                if (arrayList4 != null) {
                    if (z7 && !arrayList4.isEmpty()) {
                        int size18 = arrayList4.size();
                        str7 = strQ;
                        int i59 = 0;
                        while (true) {
                            if (i59 < size18) {
                                Object obj11 = arrayList4.get(i59);
                                i59++;
                                if (((Number) obj11).intValue() > 0) {
                                    arrayList15 = arrayList4;
                                    break;
                                }
                            }
                        }
                        if (arrayList15 == null) {
                            arrayList16 = new ArrayList();
                            size11 = arrayList15.size();
                            i30 = 0;
                            while (true) {
                                mx6Var = mx6VarH0;
                                if (i30 < size11) {
                                    break;
                                }
                                obj5 = arrayList15.get(i30);
                                i30++;
                                if (((Number) obj5).intValue() > 0) {
                                    arrayList16.add(obj5);
                                }
                                mx6VarH0 = mx6Var;
                            }
                            listM1 = ql2.m1(arrayList16);
                            List listO2 = bn1.O(1, 2, 3);
                            arrayList17 = new ArrayList(rl2.t0(listO2, 10));
                            it4 = listO2.iterator();
                            while (it4.hasNext()) {
                                size14 = ((listM1.size() * ((Number) it4.next()).intValue()) / 4) - 1;
                                if (size14 < 0) {
                                    size14 = 0;
                                }
                                arrayList17.add(Integer.valueOf(((Number) listM1.get(size14)).intValue()));
                            }
                            arrayList18 = new ArrayList(i4);
                            i31 = 0;
                            while (i31 < i4) {
                                num2 = (Integer) ql2.N0(i31, arrayList15);
                                if (num2 != null) {
                                    iIntValue = num2.intValue();
                                    if (iIntValue <= 0) {
                                        i31 = i31;
                                        i41 = 0;
                                    } else {
                                        if (arrayList17.isEmpty()) {
                                            i43 = 0;
                                        } else {
                                            size13 = arrayList17.size();
                                            i42 = 0;
                                            i43 = 0;
                                            while (i42 < size13) {
                                                obj4 = arrayList17.get(i42);
                                                i42++;
                                                int i60 = size13;
                                                if (iIntValue <= ((Number) obj4).intValue() && (i43 = i43 + 1) < 0) {
                                                    bn1.a0();
                                                    throw null;
                                                }
                                                size13 = i60;
                                            }
                                        }
                                        i41 = 1 + i43;
                                    }
                                } else {
                                    i31 = i31;
                                    i41 = -1;
                                }
                                arrayList18.add(Integer.valueOf(i41));
                                i31++;
                                listM1 = listM1;
                            }
                            List list6 = listM1;
                            size12 = arrayList15.size();
                            i32 = -1;
                            u47Var = null;
                            i33 = 0;
                            i34 = 0;
                            while (i34 < size12) {
                                obj3 = arrayList15.get(i34);
                                i34++;
                                i38 = i33 + 1;
                                if (i33 >= 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                if (((Number) obj3).intValue() > 0) {
                                    arrayList21 = arrayList15;
                                    if (i32 < 0) {
                                        i40 = i33;
                                    } else {
                                        i40 = i32;
                                    }
                                    i39 = size12;
                                    if (u47Var != null) {
                                        arrayList22 = arrayList18;
                                        if (i33 - i40 > u47Var.t - u47Var.q) {
                                        }
                                    } else {
                                        arrayList22 = arrayList18;
                                    }
                                    u47Var = new u47(i40, i33, 1);
                                } else {
                                    arrayList21 = arrayList15;
                                    i39 = size12;
                                    arrayList22 = arrayList18;
                                    i40 = -1;
                                }
                                size12 = i39;
                                i33 = i38;
                                arrayList18 = arrayList22;
                                i32 = i40;
                                arrayList15 = arrayList21;
                            }
                            ArrayList arrayList30 = arrayList15;
                            ArrayList arrayList31 = arrayList18;
                            if (u47Var != null || (u47Var.t - u47Var.q) + 1 < 3) {
                                u47Var = null;
                            }
                            int iP1 = ql2.p1(arrayList30);
                            int size19 = list6.size();
                            qwi qwiVarF3 = kcgVar.f(iP1);
                            str8 = str;
                            String strC9 = kcgVar.c(gz1.m0, size19, lra.p(qwiVarF3.a, str8, qwiVarF3.b), kcgVar.b(size19));
                            if (num == null) {
                                strC5 = null;
                            } else {
                                if (num.intValue() < 3) {
                                    num = null;
                                }
                                if (num != null) {
                                    int iIntValue3 = num.intValue();
                                    strC5 = kcgVar.c(gz1.n0, iIntValue3, kcgVar.b(iIntValue3));
                                } else {
                                    strC5 = null;
                                }
                            }
                            mx6 mx6VarH4 = ayc.h0(arrayList31);
                            mx6 mx6VarH5 = ayc.h0(bn1.O(kcgVar.e(gz1.T, new String[0]), kcgVar.e(gz1.U, new String[0])));
                            u47 u47Var2 = new u47(1, 12, 1);
                            arrayList19 = new ArrayList(rl2.t0(u47Var2, 10));
                            it5 = u47Var2.iterator();
                            while (true) {
                                t47Var2 = (t47) it5;
                                if (t47Var2.u) {
                                    break;
                                }
                                arrayList19.add(r0.y(new ea8(2026, t47Var2.nextInt(), 1), "LLLLL"));
                                it5 = it5;
                                mx6VarH1 = mx6VarH1;
                            }
                            mx6Var2 = mx6VarH1;
                            mx6 mx6VarH6 = ayc.h0(arrayList19);
                            if (i4 > 365) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5) {
                                i35 = 29;
                            } else {
                                i35 = 28;
                            }
                            listO = bn1.O(31, Integer.valueOf(i35), 31, 30, 31, 30, 31, 31, 30, 31, 30, 31);
                            numValueOf5 = 0;
                            iT0 = rl2.t0(listO, 9);
                            if (iT0 == 0) {
                                listN2 = bn1.N(numValueOf5);
                            } else {
                                arrayList20 = new ArrayList(iT0 + 1);
                                arrayList20.add(numValueOf5);
                                it6 = listO.iterator();
                                while (it6.hasNext()) {
                                    numValueOf5 = Integer.valueOf(numValueOf5.intValue() + ((Number) it6.next()).intValue());
                                    arrayList20.add(numValueOf5);
                                }
                                listN2 = arrayList20;
                            }
                            mx6 mx6VarH7 = ayc.h0(ql2.H0(listN2));
                            if (u47Var != null) {
                                i36 = u47Var.q;
                                i37 = u47Var.t;
                            } else {
                                i36 = -1;
                                i37 = -1;
                            }
                            hkeVar = new hke(strC9, strC5, mx6VarH4, mx6VarH5, mx6VarH6, mx6VarH7, i36, i37);
                        }
                        listQ2 = ql2.q1(rubVar.j, 7);
                        if (listQ2.size() >= 4) {
                            list = listQ2;
                        } else {
                            list = null;
                        }
                        if (list == null) {
                            i6 = 7;
                            uLocale2 = uLocale;
                            mx6Var3 = mx6VarH2;
                            ikeVar = null;
                        } else {
                            t47Var = (t47) bn1.E(list).iterator();
                            if (!t47Var.u) {
                                w46.b();
                                return null;
                            }
                            iNextInt = t47Var.nextInt();
                            if (t47Var.u) {
                                i5 = ((c0d) list.get(iNextInt)).c;
                                i6 = 7;
                                while (true) {
                                    iNextInt2 = t47Var.nextInt();
                                    i7 = ((c0d) list.get(iNextInt2)).c;
                                    if (i5 < i7) {
                                        iNextInt = iNextInt2;
                                    } else {
                                        i7 = i5;
                                    }
                                    if (!t47Var.u) {
                                        break;
                                    }
                                    i5 = i7;
                                    i6 = i6;
                                    nz1Var = nz1Var;
                                    i56 = i56;
                                    mx6VarH2 = mx6VarH2;
                                    gz1Var = gz1Var;
                                    str6 = str6;
                                    uLocale = uLocale;
                                }
                            } else {
                                i6 = 7;
                            }
                            List listN3 = bn1.N(list.get(iNextInt));
                            arrayList5 = new ArrayList();
                            it = list.iterator();
                            i8 = 0;
                            while (it.hasNext()) {
                                it2 = it;
                                next = it2.next();
                                i13 = i8 + 1;
                                if (i8 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                if (i8 != iNextInt) {
                                    arrayList5.add(next);
                                }
                                it = it2;
                                i8 = i13;
                            }
                            arrayListF1 = ql2.f1(listN3, arrayList5);
                            String strE4 = kcgVar.e(gz1.V, new String[0]);
                            int size20 = arrayListF1.size();
                            uLocale2 = uLocale;
                            i9 = 0;
                            i10 = 0;
                            for (size = arrayListF1.size(); i9 < size; size = size) {
                                Object obj12 = arrayListF1.get(i9);
                                i9++;
                                i10 += ((c0d) obj12).c;
                            }
                            String strB2 = kcgVar.b(size20);
                            qwi qwiVarF4 = kcgVar.f(i10);
                            String strC10 = kcgVar.c(gz1.o0, size20, strB2, lra.p(qwiVarF4.a, str8, qwiVarF4.b));
                            arrayList6 = new ArrayList(rl2.t0(arrayListF1, 10));
                            i11 = 0;
                            for (size2 = arrayListF1.size(); i11 < size2; size2 = size2) {
                                Object obj13 = arrayListF1.get(i11);
                                i11++;
                                arrayList6.add(((c0d) obj13).a);
                            }
                            mx6 mx6VarH8 = ayc.h0(arrayList6);
                            mx6Var3 = mx6VarH2;
                            arrayList7 = new ArrayList(rl2.t0(arrayListF1, 10));
                            size3 = arrayListF1.size();
                            i12 = 0;
                            while (i12 < size3) {
                                Object obj14 = arrayListF1.get(i12);
                                i12++;
                                ArrayList arrayList32 = arrayListF1;
                                str9 = ((c0d) obj14).b;
                                if (str9 == null) {
                                    str9 = str36;
                                }
                                arrayList7.add(str9);
                                arrayListF1 = arrayList32;
                            }
                            ikeVar = new ike(strE4, strC10, mx6VarH8, ayc.h0(arrayList7));
                        }
                        arrayList8 = rubVar.m;
                        if (!z7 || arrayList8.isEmpty()) {
                            arrayList8 = null;
                            break;
                        }
                        int size21 = arrayList8.size();
                        int i61 = 0;
                        do {
                            if (i61 >= size21) {
                                arrayList8 = null;
                                break;
                            }
                            obj2 = arrayList8.get(i61);
                            i61++;
                        } while (((wu3) obj2).b() <= 0);
                        if (arrayList8 == null) {
                            ikeVar2 = ikeVar;
                            tkeVar = null;
                        } else {
                            size4 = arrayList8.size();
                            i14 = 0;
                            i15 = 0;
                            while (i15 < size4) {
                                Object obj15 = arrayList8.get(i15);
                                i15++;
                                i14 += ((wu3) obj15).d;
                            }
                            size5 = arrayList8.size();
                            i16 = 0;
                            i17 = 0;
                            while (i17 < size5) {
                                Object obj16 = arrayList8.get(i17);
                                i17++;
                                i16 += ((wu3) obj16).e;
                                ikeVar = ikeVar;
                            }
                            ikeVar2 = ikeVar;
                            String strE5 = kcgVar.e(gz1.b0, new String[0]);
                            ea8 ea8Var2 = ((wu3) ql2.K0(arrayList8)).a;
                            ea8 ea8Var3 = ((wu3) ql2.S0(arrayList8)).a;
                            i18 = i14;
                            String bestPattern = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                            bestPattern.getClass();
                            String strY2 = r0.y(ea8Var2, bestPattern);
                            String bestPattern2 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                            bestPattern2.getClass();
                            String strE6 = kcgVar.e(gz1.c0, strY2, r0.y(ea8Var3, bestPattern2));
                            size6 = arrayList8.size();
                            iB = 0;
                            i19 = 0;
                            while (i19 < size6) {
                                Object obj17 = arrayList8.get(i19);
                                i19++;
                                iB += ((wu3) obj17).b();
                            }
                            String strE7 = kcgVar.e(gz1.d0, kcgVar.b(iB / 60), kcgVar.b(iB % 60));
                            int size22 = arrayList8.size();
                            String strC11 = kcgVar.c(gz1.q0, size22, kcgVar.b(size22));
                            numValueOf2 = Integer.valueOf(i18);
                            if (i18 <= 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                int iIntValue4 = numValueOf2.intValue();
                                strC2 = kcgVar.c(gz1.r0, iIntValue4, kcgVar.b(iIntValue4));
                            } else {
                                strC2 = null;
                            }
                            numValueOf3 = Integer.valueOf(i16);
                            if (i16 <= 0) {
                                numValueOf3 = null;
                            }
                            if (numValueOf3 != null) {
                                int iIntValue5 = numValueOf3.intValue();
                                strC3 = kcgVar.c(gz1Var, iIntValue5, kcgVar.b(iIntValue5));
                            } else {
                                strC3 = null;
                            }
                            arrayList9 = new ArrayList(rl2.t0(arrayList8, 10));
                            size7 = arrayList8.size();
                            for (i20 = 0; i20 < size7; i20++) {
                                wu3 wu3Var = (wu3) arrayList8.get(i20);
                                arrayList9.add(new uke(wu3Var.b, wu3Var.c, r0.y(wu3Var.a, "EEEEE")));
                                size7 = size7;
                            }
                            tkeVar = new tke(strE5, strE6, strE7, strC11, strC2, strC3, ayc.h0(arrayList9), ayc.h0(ql2.q1(rubVar.i, 3)));
                        }
                        es9Var = rubVar.n;
                        if (es9Var == null) {
                            i21 = i56;
                            bz1Var = bz1Var2;
                            nz1Var2 = nz1Var;
                            jkeVar = null;
                        } else {
                            if (z7 || es9Var.c.isEmpty()) {
                                es9Var = null;
                            }
                            if (es9Var != null) {
                                map = es9Var.c;
                                ea8Var = es9Var.a;
                                eu3.Companion.getClass();
                                iA = ia8.a(ea8Var, tl8.I(ea8Var, 1, eu3.b));
                                firstDayOfWeek = Calendar.getInstance((ULocale) r0.t).getFirstDayOfWeek();
                                if (firstDayOfWeek == 1) {
                                    i24 = i6;
                                } else {
                                    i24 = firstDayOfWeek - 1;
                                }
                                arrayList12 = new ArrayList(iA);
                                i25 = 0;
                                while (i25 < iA) {
                                    eu3.Companion.getClass();
                                    int i62 = i24;
                                    ea8VarI = tl8.I(ea8Var, i25, eu3.a);
                                    int i63 = i25 + 1;
                                    nz1 nz1Var5 = nz1Var;
                                    cs9Var = (cs9) map.get(Integer.valueOf(i63));
                                    Map map2 = map;
                                    int i64 = i56;
                                    String strB3 = kcgVar.b(i63);
                                    if (cs9Var != null) {
                                        str17 = cs9Var.a;
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                        str17 = null;
                                    }
                                    bz1 bz1Var4 = bz1Var2;
                                    if (ea8VarI.compareTo(es9Var.b) > 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    arrayList12.add(new kke(strB3, str17, z3, z4));
                                    i24 = i62;
                                    map = map2;
                                    nz1Var = nz1Var5;
                                    i56 = i64;
                                    i25 = i63;
                                    bz1Var2 = bz1Var4;
                                }
                                Map map3 = map;
                                nz1 nz1Var6 = nz1Var;
                                i21 = i56;
                                bz1Var = bz1Var2;
                                int iC = ez1.C(ea8Var.b());
                                eu3.Companion.getClass();
                                ea8VarZ = tl8.z(ea8Var, ((iC - i24) + 7) % 7, eu3.a);
                                it3 = map3.values().iterator();
                                i26 = 0;
                                while (it3.hasNext()) {
                                    i26 += ((cs9) it3.next()).b;
                                }
                                qwi qwiVarF5 = kcgVar.f(i26);
                                String strY3 = r0.y(ea8Var, "LLLL");
                                String strValueOf = String.valueOf(ea8Var.q.getYear());
                                String strA4 = kcgVar.a(bn1.O(kcgVar.e(gz1.e0, kcgVar.b(map3.size()), kcgVar.b(iA)), lra.p(qwiVarF5.a, str8, qwiVarF5.b)));
                                i27 = i6;
                                arrayList13 = new ArrayList(i27);
                                for (i28 = 0; i28 < i27; i28++) {
                                    eu3.Companion.getClass();
                                    arrayList13.add(ztkVar3.y(tl8.I(ea8VarZ, i28, eu3.a), "EEEEE"));
                                }
                                mx6 mx6VarH9 = ayc.h0(arrayList13);
                                int iA2 = ia8.a(ea8VarZ, ea8Var);
                                mx6 mx6VarH10 = ayc.h0(arrayList12);
                                arrayList14 = new ArrayList();
                                size10 = arrayList12.size();
                                i29 = 0;
                                while (i29 < size10) {
                                    Object obj18 = arrayList12.get(i29);
                                    i29++;
                                    str16 = ((kke) obj18).c;
                                    if (str16 != null) {
                                        arrayList14.add(str16);
                                    }
                                }
                                nz1Var2 = nz1Var6;
                                jkeVar = new jke(strY3, strValueOf, strA4, mx6VarH9, iA2, mx6VarH10, ayc.h0(ql2.y1(ql2.C1(arrayList14))));
                            } else {
                                i21 = i56;
                                bz1Var = bz1Var2;
                                nz1Var2 = nz1Var;
                                jkeVar = null;
                            }
                        }
                        String strD2 = kcgVar.d(kz1Var);
                        pw7VarW = bn1.w();
                        arrayList10 = new ArrayList();
                        for (Object obj19 : list5) {
                            pkeVar3 = pkeVar;
                            if (!e77.i((pke) obj19, pkeVar3)) {
                                arrayList10.add(obj19);
                            }
                            pkeVar = pkeVar3;
                        }
                        pkeVar2 = pkeVar;
                        size8 = arrayList10.size();
                        i22 = 0;
                        while (i22 < size8) {
                            Object obj20 = arrayList10.get(i22);
                            i22++;
                            pke pkeVar5 = (pke) obj20;
                            str15 = pkeVar5.c;
                            strM = pkeVar5.a;
                            if (str15 != null) {
                                strM = cg5.m(strM, str8, str15);
                            }
                            pw7VarW.add(new pke(strM, pkeVar5.b, null));
                        }
                        gkeVar = (gke) ql2.M0(r29);
                        if (gkeVar != null) {
                            i23 = 0;
                            pw7VarW.add(new pke(gkeVar.a, kcgVar.e(gz1.W, new String[0]), null));
                        } else {
                            i23 = 0;
                        }
                        if (pkeVar2 != null) {
                            pw7VarW.add(new pke(pkeVar2.a, kcgVar.e(gz1.X, new String[i23]), null));
                        }
                        mx6 mx6VarH11 = ayc.h0(bn1.n(pw7VarW));
                        String strE8 = kcgVar.e(gz1.Y, new String[i23]);
                        if (qwiVarF2 != null) {
                            strP = lra.p(qwiVarF2.a, str8, qwiVarF2.b);
                        } else {
                            strP = null;
                        }
                        if (strP == null) {
                            str10 = str36;
                        } else {
                            str10 = strP;
                        }
                        String strE9 = kcgVar.e(gz1.Z, new String[0]);
                        if (oa8Var != null) {
                            ea8 ea8VarA = oa8Var.a();
                            String bestPattern3 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("yMMMd");
                            bestPattern3.getClass();
                            strY = r0.y(ea8VarA, bestPattern3);
                        } else {
                            strY = null;
                        }
                        if (strY == null) {
                            str11 = str36;
                        } else {
                            str11 = strY;
                        }
                        if (oa8Var != null) {
                            LocalDateTime localDateTime = oa8Var.q;
                            int hour = localDateTime.getHour();
                            int minute = localDateTime.getMinute();
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("jmm"), uLocale2);
                            simpleDateFormat.setTimeZone(TimeZone.GMT_ZONE);
                            str12 = simpleDateFormat.format(new Date(((((long) hour) * 60) + ((long) minute)) * 60000));
                            str12.getClass();
                        } else {
                            str12 = null;
                        }
                        if (str12 == null) {
                            str13 = str36;
                        } else {
                            str13 = str12;
                        }
                        if (qwiVarF2 != null) {
                            strD = ry1.D("#" + (i21 / 60));
                        } else {
                            strD = null;
                        }
                        if (strD == null) {
                            str14 = str36;
                        } else {
                            str14 = strD;
                        }
                        ?? r0 = r42;
                        List<ske> listQ5 = ql2.q1(r0, i57);
                        arrayList11 = new ArrayList(rl2.t0(listQ5, 10));
                        for (ske skeVar : listQ5) {
                            arrayList11.add(new pke(skeVar.c, skeVar.a, null));
                        }
                        mx6 mx6VarH12 = ayc.h0(arrayList11);
                        size9 = list2.size() - ql2.q1(r0, i57).size();
                        numValueOf4 = Integer.valueOf(size9);
                        if (size9 > 0 || r0.isEmpty()) {
                            numValueOf4 = null;
                        }
                        if (numValueOf4 != null) {
                            int iIntValue6 = numValueOf4.intValue();
                            strC4 = kcgVar.c(gz1.p0, iIntValue6, kcgVar.b(iIntValue6));
                        } else {
                            strC4 = null;
                        }
                        return new lke(bz1Var, nz1Var2, str7, z12, str38, tubVar, str39, str40, str24, str2, strA3, strE3, str3, str4, str5, mx6Var, strC7, mx6Var2, mx6Var3, str6, strE, hkeVar, ikeVar2, new oke(strD2, mx6VarH11, strE8, str10, strE9, str11, str13, str14, mx6VarH12, strC4), tkeVar, mx6VarH3, strA2, jkeVar, j2, z13, z14);
                    }
                    str7 = strQ;
                    arrayList15 = null;
                    if (arrayList15 == null) {
                        arrayList16 = new ArrayList();
                        size11 = arrayList15.size();
                        i30 = 0;
                        while (true) {
                            mx6Var = mx6VarH0;
                            if (i30 < size11) {
                                break;
                                break;
                            }
                            obj5 = arrayList15.get(i30);
                            i30++;
                            if (((Number) obj5).intValue() > 0) {
                                arrayList16.add(obj5);
                            }
                            mx6VarH0 = mx6Var;
                        }
                        listM1 = ql2.m1(arrayList16);
                        List listO3 = bn1.O(1, 2, 3);
                        arrayList17 = new ArrayList(rl2.t0(listO3, 10));
                        it4 = listO3.iterator();
                        while (it4.hasNext()) {
                            size14 = ((listM1.size() * ((Number) it4.next()).intValue()) / 4) - 1;
                            if (size14 < 0) {
                                size14 = 0;
                            }
                            arrayList17.add(Integer.valueOf(((Number) listM1.get(size14)).intValue()));
                        }
                        arrayList18 = new ArrayList(i4);
                        i31 = 0;
                        while (i31 < i4) {
                            num2 = (Integer) ql2.N0(i31, arrayList15);
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                                if (iIntValue <= 0) {
                                    i31 = i31;
                                    i41 = 0;
                                } else {
                                    if (arrayList17.isEmpty()) {
                                        i43 = 0;
                                    } else {
                                        size13 = arrayList17.size();
                                        i42 = 0;
                                        i43 = 0;
                                        while (i42 < size13) {
                                            obj4 = arrayList17.get(i42);
                                            i42++;
                                            int i65 = size13;
                                            if (iIntValue <= ((Number) obj4).intValue()) {
                                            }
                                            size13 = i65;
                                        }
                                    }
                                    i41 = 1 + i43;
                                }
                            } else {
                                i31 = i31;
                                i41 = -1;
                            }
                            arrayList18.add(Integer.valueOf(i41));
                            i31++;
                            listM1 = listM1;
                        }
                        List list7 = listM1;
                        size12 = arrayList15.size();
                        i32 = -1;
                        u47Var = null;
                        i33 = 0;
                        i34 = 0;
                        while (i34 < size12) {
                            obj3 = arrayList15.get(i34);
                            i34++;
                            i38 = i33 + 1;
                            if (i33 >= 0) {
                                bn1.b0();
                                throw null;
                            }
                            if (((Number) obj3).intValue() > 0) {
                                arrayList21 = arrayList15;
                                if (i32 < 0) {
                                    i40 = i33;
                                } else {
                                    i40 = i32;
                                }
                                i39 = size12;
                                if (u47Var != null) {
                                    arrayList22 = arrayList18;
                                    if (i33 - i40 > u47Var.t - u47Var.q) {
                                    }
                                } else {
                                    arrayList22 = arrayList18;
                                }
                                u47Var = new u47(i40, i33, 1);
                            } else {
                                arrayList21 = arrayList15;
                                i39 = size12;
                                arrayList22 = arrayList18;
                                i40 = -1;
                            }
                            size12 = i39;
                            i33 = i38;
                            arrayList18 = arrayList22;
                            i32 = i40;
                            arrayList15 = arrayList21;
                        }
                        ArrayList arrayList33 = arrayList15;
                        ArrayList arrayList34 = arrayList18;
                        if (u47Var != null) {
                            u47Var = null;
                        } else {
                            u47Var = null;
                        }
                        int iP2 = ql2.p1(arrayList33);
                        int size110 = list7.size();
                        qwi qwiVarF6 = kcgVar.f(iP2);
                        str8 = str;
                        String strC12 = kcgVar.c(gz1.m0, size110, lra.p(qwiVarF6.a, str8, qwiVarF6.b), kcgVar.b(size110));
                        if (num == null) {
                            strC5 = null;
                        } else {
                            if (num.intValue() < 3) {
                                num = null;
                            }
                            if (num != null) {
                                int iIntValue7 = num.intValue();
                                strC5 = kcgVar.c(gz1.n0, iIntValue7, kcgVar.b(iIntValue7));
                            } else {
                                strC5 = null;
                            }
                        }
                        mx6 mx6VarH13 = ayc.h0(arrayList34);
                        mx6 mx6VarH14 = ayc.h0(bn1.O(kcgVar.e(gz1.T, new String[0]), kcgVar.e(gz1.U, new String[0])));
                        u47 u47Var3 = new u47(1, 12, 1);
                        arrayList19 = new ArrayList(rl2.t0(u47Var3, 10));
                        it5 = u47Var3.iterator();
                        while (true) {
                            t47Var2 = (t47) it5;
                            if (t47Var2.u) {
                                break;
                                break;
                            }
                            arrayList19.add(r0.y(new ea8(2026, t47Var2.nextInt(), 1), "LLLLL"));
                            it5 = it5;
                            mx6VarH1 = mx6VarH1;
                        }
                        mx6Var2 = mx6VarH1;
                        mx6 mx6VarH15 = ayc.h0(arrayList19);
                        if (i4 > 365) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            i35 = 29;
                        } else {
                            i35 = 28;
                        }
                        listO = bn1.O(31, Integer.valueOf(i35), 31, 30, 31, 30, 31, 31, 30, 31, 30, 31);
                        numValueOf5 = 0;
                        iT0 = rl2.t0(listO, 9);
                        if (iT0 == 0) {
                            listN2 = bn1.N(numValueOf5);
                        } else {
                            arrayList20 = new ArrayList(iT0 + 1);
                            arrayList20.add(numValueOf5);
                            it6 = listO.iterator();
                            while (it6.hasNext()) {
                                numValueOf5 = Integer.valueOf(numValueOf5.intValue() + ((Number) it6.next()).intValue());
                                arrayList20.add(numValueOf5);
                            }
                            listN2 = arrayList20;
                        }
                        mx6 mx6VarH16 = ayc.h0(ql2.H0(listN2));
                        if (u47Var != null) {
                            i36 = u47Var.q;
                            i37 = u47Var.t;
                        } else {
                            i36 = -1;
                            i37 = -1;
                        }
                        hkeVar = new hke(strC12, strC5, mx6VarH13, mx6VarH14, mx6VarH15, mx6VarH16, i36, i37);
                    }
                    listQ2 = ql2.q1(rubVar.j, 7);
                    if (listQ2.size() >= 4) {
                        list = listQ2;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        i6 = 7;
                        uLocale2 = uLocale;
                        mx6Var3 = mx6VarH2;
                        ikeVar = null;
                    } else {
                        t47Var = (t47) bn1.E(list).iterator();
                        if (!t47Var.u) {
                            w46.b();
                            return null;
                        }
                        iNextInt = t47Var.nextInt();
                        if (t47Var.u) {
                            i6 = 7;
                        } else {
                            i5 = ((c0d) list.get(iNextInt)).c;
                            i6 = 7;
                            while (true) {
                                iNextInt2 = t47Var.nextInt();
                                i7 = ((c0d) list.get(iNextInt2)).c;
                                if (i5 < i7) {
                                    iNextInt = iNextInt2;
                                } else {
                                    i7 = i5;
                                }
                                if (!t47Var.u) {
                                    break;
                                    break;
                                }
                                i5 = i7;
                                i6 = i6;
                                nz1Var = nz1Var;
                                i56 = i56;
                                mx6VarH2 = mx6VarH2;
                                gz1Var = gz1Var;
                                str6 = str6;
                                uLocale = uLocale;
                            }
                        }
                        List listN4 = bn1.N(list.get(iNextInt));
                        arrayList5 = new ArrayList();
                        it = list.iterator();
                        i8 = 0;
                        while (it.hasNext()) {
                            it2 = it;
                            next = it2.next();
                            i13 = i8 + 1;
                            if (i8 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            if (i8 != iNextInt) {
                                arrayList5.add(next);
                            }
                            it = it2;
                            i8 = i13;
                        }
                        arrayListF1 = ql2.f1(listN4, arrayList5);
                        String strE10 = kcgVar.e(gz1.V, new String[0]);
                        int size23 = arrayListF1.size();
                        uLocale2 = uLocale;
                        i9 = 0;
                        i10 = 0;
                        while (i9 < size) {
                            Object obj110 = arrayListF1.get(i9);
                            i9++;
                            i10 += ((c0d) obj110).c;
                        }
                        String strB4 = kcgVar.b(size23);
                        qwi qwiVarF7 = kcgVar.f(i10);
                        String strC13 = kcgVar.c(gz1.o0, size23, strB4, lra.p(qwiVarF7.a, str8, qwiVarF7.b));
                        arrayList6 = new ArrayList(rl2.t0(arrayListF1, 10));
                        i11 = 0;
                        while (i11 < size2) {
                            Object obj111 = arrayListF1.get(i11);
                            i11++;
                            arrayList6.add(((c0d) obj111).a);
                        }
                        mx6 mx6VarH17 = ayc.h0(arrayList6);
                        mx6Var3 = mx6VarH2;
                        arrayList7 = new ArrayList(rl2.t0(arrayListF1, 10));
                        size3 = arrayListF1.size();
                        i12 = 0;
                        while (i12 < size3) {
                            Object obj112 = arrayListF1.get(i12);
                            i12++;
                            ArrayList arrayList35 = arrayListF1;
                            str9 = ((c0d) obj112).b;
                            if (str9 == null) {
                                str9 = str36;
                            }
                            arrayList7.add(str9);
                            arrayListF1 = arrayList35;
                        }
                        ikeVar = new ike(strE10, strC13, mx6VarH17, ayc.h0(arrayList7));
                    }
                    arrayList8 = rubVar.m;
                    if (!z7) {
                        arrayList8 = null;
                        break;
                    }
                    arrayList8 = null;
                    break;
                    if (arrayList8 == null) {
                        ikeVar2 = ikeVar;
                        tkeVar = null;
                    } else {
                        size4 = arrayList8.size();
                        i14 = 0;
                        i15 = 0;
                        while (i15 < size4) {
                            Object obj113 = arrayList8.get(i15);
                            i15++;
                            i14 += ((wu3) obj113).d;
                        }
                        size5 = arrayList8.size();
                        i16 = 0;
                        i17 = 0;
                        while (i17 < size5) {
                            Object obj114 = arrayList8.get(i17);
                            i17++;
                            i16 += ((wu3) obj114).e;
                            ikeVar = ikeVar;
                        }
                        ikeVar2 = ikeVar;
                        String strE11 = kcgVar.e(gz1.b0, new String[0]);
                        ea8 ea8Var4 = ((wu3) ql2.K0(arrayList8)).a;
                        ea8 ea8Var5 = ((wu3) ql2.S0(arrayList8)).a;
                        i18 = i14;
                        String bestPattern4 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                        bestPattern4.getClass();
                        String strY4 = r0.y(ea8Var4, bestPattern4);
                        String bestPattern5 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                        bestPattern5.getClass();
                        String strE12 = kcgVar.e(gz1.c0, strY4, r0.y(ea8Var5, bestPattern5));
                        size6 = arrayList8.size();
                        iB = 0;
                        i19 = 0;
                        while (i19 < size6) {
                            Object obj115 = arrayList8.get(i19);
                            i19++;
                            iB += ((wu3) obj115).b();
                        }
                        String strE13 = kcgVar.e(gz1.d0, kcgVar.b(iB / 60), kcgVar.b(iB % 60));
                        int size24 = arrayList8.size();
                        String strC14 = kcgVar.c(gz1.q0, size24, kcgVar.b(size24));
                        numValueOf2 = Integer.valueOf(i18);
                        if (i18 <= 0) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            int iIntValue8 = numValueOf2.intValue();
                            strC2 = kcgVar.c(gz1.r0, iIntValue8, kcgVar.b(iIntValue8));
                        } else {
                            strC2 = null;
                        }
                        numValueOf3 = Integer.valueOf(i16);
                        if (i16 <= 0) {
                            numValueOf3 = null;
                        }
                        if (numValueOf3 != null) {
                            int iIntValue9 = numValueOf3.intValue();
                            strC3 = kcgVar.c(gz1Var, iIntValue9, kcgVar.b(iIntValue9));
                        } else {
                            strC3 = null;
                        }
                        arrayList9 = new ArrayList(rl2.t0(arrayList8, 10));
                        size7 = arrayList8.size();
                        while (i20 < size7) {
                            wu3 wu3Var2 = (wu3) arrayList8.get(i20);
                            arrayList9.add(new uke(wu3Var2.b, wu3Var2.c, r0.y(wu3Var2.a, "EEEEE")));
                            size7 = size7;
                        }
                        tkeVar = new tke(strE11, strE12, strE13, strC14, strC2, strC3, ayc.h0(arrayList9), ayc.h0(ql2.q1(rubVar.i, 3)));
                    }
                    es9Var = rubVar.n;
                    if (es9Var == null) {
                        i21 = i56;
                        bz1Var = bz1Var2;
                        nz1Var2 = nz1Var;
                        jkeVar = null;
                    } else {
                        if (z7) {
                            es9Var = null;
                        } else {
                            es9Var = null;
                        }
                        if (es9Var != null) {
                            map = es9Var.c;
                            ea8Var = es9Var.a;
                            eu3.Companion.getClass();
                            iA = ia8.a(ea8Var, tl8.I(ea8Var, 1, eu3.b));
                            firstDayOfWeek = Calendar.getInstance((ULocale) r0.t).getFirstDayOfWeek();
                            if (firstDayOfWeek == 1) {
                                i24 = i6;
                            } else {
                                i24 = firstDayOfWeek - 1;
                            }
                            arrayList12 = new ArrayList(iA);
                            i25 = 0;
                            while (i25 < iA) {
                                eu3.Companion.getClass();
                                int i66 = i24;
                                ea8VarI = tl8.I(ea8Var, i25, eu3.a);
                                int i67 = i25 + 1;
                                nz1 nz1Var7 = nz1Var;
                                cs9Var = (cs9) map.get(Integer.valueOf(i67));
                                Map map4 = map;
                                int i68 = i56;
                                String strB5 = kcgVar.b(i67);
                                if (cs9Var != null) {
                                    str17 = cs9Var.a;
                                    z3 = true;
                                } else {
                                    z3 = false;
                                    str17 = null;
                                }
                                bz1 bz1Var5 = bz1Var2;
                                if (ea8VarI.compareTo(es9Var.b) > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                arrayList12.add(new kke(strB5, str17, z3, z4));
                                i24 = i66;
                                map = map4;
                                nz1Var = nz1Var7;
                                i56 = i68;
                                i25 = i67;
                                bz1Var2 = bz1Var5;
                            }
                            Map map5 = map;
                            nz1 nz1Var8 = nz1Var;
                            i21 = i56;
                            bz1Var = bz1Var2;
                            int iC2 = ez1.C(ea8Var.b());
                            eu3.Companion.getClass();
                            ea8VarZ = tl8.z(ea8Var, ((iC2 - i24) + 7) % 7, eu3.a);
                            it3 = map5.values().iterator();
                            i26 = 0;
                            while (it3.hasNext()) {
                                i26 += ((cs9) it3.next()).b;
                            }
                            qwi qwiVarF8 = kcgVar.f(i26);
                            String strY5 = r0.y(ea8Var, "LLLL");
                            String strValueOf2 = String.valueOf(ea8Var.q.getYear());
                            String strA5 = kcgVar.a(bn1.O(kcgVar.e(gz1.e0, kcgVar.b(map5.size()), kcgVar.b(iA)), lra.p(qwiVarF8.a, str8, qwiVarF8.b)));
                            i27 = i6;
                            arrayList13 = new ArrayList(i27);
                            while (i28 < i27) {
                                eu3.Companion.getClass();
                                arrayList13.add(ztkVar3.y(tl8.I(ea8VarZ, i28, eu3.a), "EEEEE"));
                            }
                            mx6 mx6VarH18 = ayc.h0(arrayList13);
                            int iA3 = ia8.a(ea8VarZ, ea8Var);
                            mx6 mx6VarH19 = ayc.h0(arrayList12);
                            arrayList14 = new ArrayList();
                            size10 = arrayList12.size();
                            i29 = 0;
                            while (i29 < size10) {
                                Object obj116 = arrayList12.get(i29);
                                i29++;
                                str16 = ((kke) obj116).c;
                                if (str16 != null) {
                                    arrayList14.add(str16);
                                }
                            }
                            nz1Var2 = nz1Var8;
                            jkeVar = new jke(strY5, strValueOf2, strA5, mx6VarH18, iA3, mx6VarH19, ayc.h0(ql2.y1(ql2.C1(arrayList14))));
                        } else {
                            i21 = i56;
                            bz1Var = bz1Var2;
                            nz1Var2 = nz1Var;
                            jkeVar = null;
                        }
                    }
                    String strD3 = kcgVar.d(kz1Var);
                    pw7VarW = bn1.w();
                    arrayList10 = new ArrayList();
                    while (r3.hasNext()) {
                        pkeVar3 = pkeVar;
                        if (!e77.i((pke) obj19, pkeVar3)) {
                            arrayList10.add(obj19);
                        }
                        pkeVar = pkeVar3;
                    }
                    pkeVar2 = pkeVar;
                    size8 = arrayList10.size();
                    i22 = 0;
                    while (i22 < size8) {
                        Object obj21 = arrayList10.get(i22);
                        i22++;
                        pke pkeVar6 = (pke) obj21;
                        str15 = pkeVar6.c;
                        strM = pkeVar6.a;
                        if (str15 != null) {
                            strM = cg5.m(strM, str8, str15);
                        }
                        pw7VarW.add(new pke(strM, pkeVar6.b, null));
                    }
                    gkeVar = (gke) ql2.M0(r29);
                    if (gkeVar != null) {
                        i23 = 0;
                        pw7VarW.add(new pke(gkeVar.a, kcgVar.e(gz1.W, new String[0]), null));
                    } else {
                        i23 = 0;
                    }
                    if (pkeVar2 != null) {
                        pw7VarW.add(new pke(pkeVar2.a, kcgVar.e(gz1.X, new String[i23]), null));
                    }
                    mx6 mx6VarH110 = ayc.h0(bn1.n(pw7VarW));
                    String strE14 = kcgVar.e(gz1.Y, new String[i23]);
                    if (qwiVarF2 != null) {
                        strP = lra.p(qwiVarF2.a, str8, qwiVarF2.b);
                    } else {
                        strP = null;
                    }
                    if (strP == null) {
                        str10 = str36;
                    } else {
                        str10 = strP;
                    }
                    String strE15 = kcgVar.e(gz1.Z, new String[0]);
                    if (oa8Var != null) {
                        ea8 ea8VarA2 = oa8Var.a();
                        String bestPattern6 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("yMMMd");
                        bestPattern6.getClass();
                        strY = r0.y(ea8VarA2, bestPattern6);
                    } else {
                        strY = null;
                    }
                    if (strY == null) {
                        str11 = str36;
                    } else {
                        str11 = strY;
                    }
                    if (oa8Var != null) {
                        LocalDateTime localDateTime2 = oa8Var.q;
                        int hour2 = localDateTime2.getHour();
                        int minute2 = localDateTime2.getMinute();
                        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("jmm"), uLocale2);
                        simpleDateFormat2.setTimeZone(TimeZone.GMT_ZONE);
                        str12 = simpleDateFormat2.format(new Date(((((long) hour2) * 60) + ((long) minute2)) * 60000));
                        str12.getClass();
                    } else {
                        str12 = null;
                    }
                    if (str12 == null) {
                        str13 = str36;
                    } else {
                        str13 = str12;
                    }
                    if (qwiVarF2 != null) {
                        strD = ry1.D("#" + (i21 / 60));
                    } else {
                        strD = null;
                    }
                    if (strD == null) {
                        str14 = str36;
                    } else {
                        str14 = strD;
                    }
                    ?? r2 = r42;
                    List<ske> listQ6 = ql2.q1(r2, i57);
                    arrayList11 = new ArrayList(rl2.t0(listQ6, 10));
                    while (r3.hasNext()) {
                        arrayList11.add(new pke(skeVar.c, skeVar.a, null));
                    }
                    mx6 mx6VarH111 = ayc.h0(arrayList11);
                    size9 = list2.size() - ql2.q1(r2, i57).size();
                    numValueOf4 = Integer.valueOf(size9);
                    if (size9 > 0) {
                        numValueOf4 = null;
                    } else {
                        numValueOf4 = null;
                    }
                    if (numValueOf4 != null) {
                        int iIntValue10 = numValueOf4.intValue();
                        strC4 = kcgVar.c(gz1.p0, iIntValue10, kcgVar.b(iIntValue10));
                    } else {
                        strC4 = null;
                    }
                    return new lke(bz1Var, nz1Var2, str7, z12, str38, tubVar, str39, str40, str24, str2, strA3, strE3, str3, str4, str5, mx6Var, strC7, mx6Var2, mx6Var3, str6, strE, hkeVar, ikeVar2, new oke(strD3, mx6VarH110, strE14, str10, strE15, str11, str13, str14, mx6VarH111, strC4), tkeVar, mx6VarH3, strA2, jkeVar, j2, z13, z14);
                }
                str7 = strQ;
                mx6Var = mx6VarH0;
                str8 = str;
                mx6Var2 = mx6VarH1;
                hkeVar = null;
                listQ2 = ql2.q1(rubVar.j, 7);
                if (listQ2.size() >= 4) {
                    list = listQ2;
                } else {
                    list = null;
                }
                if (list == null) {
                    i6 = 7;
                    uLocale2 = uLocale;
                    mx6Var3 = mx6VarH2;
                    ikeVar = null;
                } else {
                    t47Var = (t47) bn1.E(list).iterator();
                    if (!t47Var.u) {
                        w46.b();
                        return null;
                    }
                    iNextInt = t47Var.nextInt();
                    if (t47Var.u) {
                        i6 = 7;
                    } else {
                        i5 = ((c0d) list.get(iNextInt)).c;
                        i6 = 7;
                        while (true) {
                            iNextInt2 = t47Var.nextInt();
                            i7 = ((c0d) list.get(iNextInt2)).c;
                            if (i5 < i7) {
                                iNextInt = iNextInt2;
                            } else {
                                i7 = i5;
                            }
                            if (!t47Var.u) {
                                break;
                                break;
                            }
                            i5 = i7;
                            i6 = i6;
                            nz1Var = nz1Var;
                            i56 = i56;
                            mx6VarH2 = mx6VarH2;
                            gz1Var = gz1Var;
                            str6 = str6;
                            uLocale = uLocale;
                        }
                    }
                    List listN5 = bn1.N(list.get(iNextInt));
                    arrayList5 = new ArrayList();
                    it = list.iterator();
                    i8 = 0;
                    while (it.hasNext()) {
                        it2 = it;
                        next = it2.next();
                        i13 = i8 + 1;
                        if (i8 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        if (i8 != iNextInt) {
                            arrayList5.add(next);
                        }
                        it = it2;
                        i8 = i13;
                    }
                    arrayListF1 = ql2.f1(listN5, arrayList5);
                    String strE16 = kcgVar.e(gz1.V, new String[0]);
                    int size25 = arrayListF1.size();
                    uLocale2 = uLocale;
                    i9 = 0;
                    i10 = 0;
                    while (i9 < size) {
                        Object obj117 = arrayListF1.get(i9);
                        i9++;
                        i10 += ((c0d) obj117).c;
                    }
                    String strB6 = kcgVar.b(size25);
                    qwi qwiVarF9 = kcgVar.f(i10);
                    String strC15 = kcgVar.c(gz1.o0, size25, strB6, lra.p(qwiVarF9.a, str8, qwiVarF9.b));
                    arrayList6 = new ArrayList(rl2.t0(arrayListF1, 10));
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj118 = arrayListF1.get(i11);
                        i11++;
                        arrayList6.add(((c0d) obj118).a);
                    }
                    mx6 mx6VarH112 = ayc.h0(arrayList6);
                    mx6Var3 = mx6VarH2;
                    arrayList7 = new ArrayList(rl2.t0(arrayListF1, 10));
                    size3 = arrayListF1.size();
                    i12 = 0;
                    while (i12 < size3) {
                        Object obj119 = arrayListF1.get(i12);
                        i12++;
                        ArrayList arrayList36 = arrayListF1;
                        str9 = ((c0d) obj119).b;
                        if (str9 == null) {
                            str9 = str36;
                        }
                        arrayList7.add(str9);
                        arrayListF1 = arrayList36;
                    }
                    ikeVar = new ike(strE16, strC15, mx6VarH112, ayc.h0(arrayList7));
                }
                arrayList8 = rubVar.m;
                if (!z7) {
                    arrayList8 = null;
                    break;
                }
                arrayList8 = null;
                break;
                if (arrayList8 == null) {
                    ikeVar2 = ikeVar;
                    tkeVar = null;
                } else {
                    size4 = arrayList8.size();
                    i14 = 0;
                    i15 = 0;
                    while (i15 < size4) {
                        Object obj1110 = arrayList8.get(i15);
                        i15++;
                        i14 += ((wu3) obj1110).d;
                    }
                    size5 = arrayList8.size();
                    i16 = 0;
                    i17 = 0;
                    while (i17 < size5) {
                        Object obj1111 = arrayList8.get(i17);
                        i17++;
                        i16 += ((wu3) obj1111).e;
                        ikeVar = ikeVar;
                    }
                    ikeVar2 = ikeVar;
                    String strE17 = kcgVar.e(gz1.b0, new String[0]);
                    ea8 ea8Var6 = ((wu3) ql2.K0(arrayList8)).a;
                    ea8 ea8Var7 = ((wu3) ql2.S0(arrayList8)).a;
                    i18 = i14;
                    String bestPattern7 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                    bestPattern7.getClass();
                    String strY6 = r0.y(ea8Var6, bestPattern7);
                    String bestPattern8 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                    bestPattern8.getClass();
                    String strE18 = kcgVar.e(gz1.c0, strY6, r0.y(ea8Var7, bestPattern8));
                    size6 = arrayList8.size();
                    iB = 0;
                    i19 = 0;
                    while (i19 < size6) {
                        Object obj1112 = arrayList8.get(i19);
                        i19++;
                        iB += ((wu3) obj1112).b();
                    }
                    String strE19 = kcgVar.e(gz1.d0, kcgVar.b(iB / 60), kcgVar.b(iB % 60));
                    int size26 = arrayList8.size();
                    String strC16 = kcgVar.c(gz1.q0, size26, kcgVar.b(size26));
                    numValueOf2 = Integer.valueOf(i18);
                    if (i18 <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        int iIntValue11 = numValueOf2.intValue();
                        strC2 = kcgVar.c(gz1.r0, iIntValue11, kcgVar.b(iIntValue11));
                    } else {
                        strC2 = null;
                    }
                    numValueOf3 = Integer.valueOf(i16);
                    if (i16 <= 0) {
                        numValueOf3 = null;
                    }
                    if (numValueOf3 != null) {
                        int iIntValue12 = numValueOf3.intValue();
                        strC3 = kcgVar.c(gz1Var, iIntValue12, kcgVar.b(iIntValue12));
                    } else {
                        strC3 = null;
                    }
                    arrayList9 = new ArrayList(rl2.t0(arrayList8, 10));
                    size7 = arrayList8.size();
                    while (i20 < size7) {
                        wu3 wu3Var3 = (wu3) arrayList8.get(i20);
                        arrayList9.add(new uke(wu3Var3.b, wu3Var3.c, r0.y(wu3Var3.a, "EEEEE")));
                        size7 = size7;
                    }
                    tkeVar = new tke(strE17, strE18, strE19, strC16, strC2, strC3, ayc.h0(arrayList9), ayc.h0(ql2.q1(rubVar.i, 3)));
                }
                es9Var = rubVar.n;
                if (es9Var == null) {
                    i21 = i56;
                    bz1Var = bz1Var2;
                    nz1Var2 = nz1Var;
                    jkeVar = null;
                } else {
                    if (z7) {
                        es9Var = null;
                    } else {
                        es9Var = null;
                    }
                    if (es9Var != null) {
                        map = es9Var.c;
                        ea8Var = es9Var.a;
                        eu3.Companion.getClass();
                        iA = ia8.a(ea8Var, tl8.I(ea8Var, 1, eu3.b));
                        firstDayOfWeek = Calendar.getInstance((ULocale) r0.t).getFirstDayOfWeek();
                        if (firstDayOfWeek == 1) {
                            i24 = i6;
                        } else {
                            i24 = firstDayOfWeek - 1;
                        }
                        arrayList12 = new ArrayList(iA);
                        i25 = 0;
                        while (i25 < iA) {
                            eu3.Companion.getClass();
                            int i69 = i24;
                            ea8VarI = tl8.I(ea8Var, i25, eu3.a);
                            int i610 = i25 + 1;
                            nz1 nz1Var9 = nz1Var;
                            cs9Var = (cs9) map.get(Integer.valueOf(i610));
                            Map map6 = map;
                            int i611 = i56;
                            String strB7 = kcgVar.b(i610);
                            if (cs9Var != null) {
                                str17 = cs9Var.a;
                                z3 = true;
                            } else {
                                z3 = false;
                                str17 = null;
                            }
                            bz1 bz1Var6 = bz1Var2;
                            if (ea8VarI.compareTo(es9Var.b) > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            arrayList12.add(new kke(strB7, str17, z3, z4));
                            i24 = i69;
                            map = map6;
                            nz1Var = nz1Var9;
                            i56 = i611;
                            i25 = i610;
                            bz1Var2 = bz1Var6;
                        }
                        Map map7 = map;
                        nz1 nz1Var10 = nz1Var;
                        i21 = i56;
                        bz1Var = bz1Var2;
                        int iC3 = ez1.C(ea8Var.b());
                        eu3.Companion.getClass();
                        ea8VarZ = tl8.z(ea8Var, ((iC3 - i24) + 7) % 7, eu3.a);
                        it3 = map7.values().iterator();
                        i26 = 0;
                        while (it3.hasNext()) {
                            i26 += ((cs9) it3.next()).b;
                        }
                        qwi qwiVarF10 = kcgVar.f(i26);
                        String strY7 = r0.y(ea8Var, "LLLL");
                        String strValueOf3 = String.valueOf(ea8Var.q.getYear());
                        String strA6 = kcgVar.a(bn1.O(kcgVar.e(gz1.e0, kcgVar.b(map7.size()), kcgVar.b(iA)), lra.p(qwiVarF10.a, str8, qwiVarF10.b)));
                        i27 = i6;
                        arrayList13 = new ArrayList(i27);
                        while (i28 < i27) {
                            eu3.Companion.getClass();
                            arrayList13.add(ztkVar3.y(tl8.I(ea8VarZ, i28, eu3.a), "EEEEE"));
                        }
                        mx6 mx6VarH113 = ayc.h0(arrayList13);
                        int iA4 = ia8.a(ea8VarZ, ea8Var);
                        mx6 mx6VarH114 = ayc.h0(arrayList12);
                        arrayList14 = new ArrayList();
                        size10 = arrayList12.size();
                        i29 = 0;
                        while (i29 < size10) {
                            Object obj1113 = arrayList12.get(i29);
                            i29++;
                            str16 = ((kke) obj1113).c;
                            if (str16 != null) {
                                arrayList14.add(str16);
                            }
                        }
                        nz1Var2 = nz1Var10;
                        jkeVar = new jke(strY7, strValueOf3, strA6, mx6VarH113, iA4, mx6VarH114, ayc.h0(ql2.y1(ql2.C1(arrayList14))));
                    } else {
                        i21 = i56;
                        bz1Var = bz1Var2;
                        nz1Var2 = nz1Var;
                        jkeVar = null;
                    }
                }
                String strD4 = kcgVar.d(kz1Var);
                pw7VarW = bn1.w();
                arrayList10 = new ArrayList();
                while (r3.hasNext()) {
                    pkeVar3 = pkeVar;
                    if (!e77.i((pke) obj19, pkeVar3)) {
                        arrayList10.add(obj19);
                    }
                    pkeVar = pkeVar3;
                }
                pkeVar2 = pkeVar;
                size8 = arrayList10.size();
                i22 = 0;
                while (i22 < size8) {
                    Object obj22 = arrayList10.get(i22);
                    i22++;
                    pke pkeVar7 = (pke) obj22;
                    str15 = pkeVar7.c;
                    strM = pkeVar7.a;
                    if (str15 != null) {
                        strM = cg5.m(strM, str8, str15);
                    }
                    pw7VarW.add(new pke(strM, pkeVar7.b, null));
                }
                gkeVar = (gke) ql2.M0(r29);
                if (gkeVar != null) {
                    i23 = 0;
                    pw7VarW.add(new pke(gkeVar.a, kcgVar.e(gz1.W, new String[0]), null));
                } else {
                    i23 = 0;
                }
                if (pkeVar2 != null) {
                    pw7VarW.add(new pke(pkeVar2.a, kcgVar.e(gz1.X, new String[i23]), null));
                }
                mx6 mx6VarH115 = ayc.h0(bn1.n(pw7VarW));
                String strE110 = kcgVar.e(gz1.Y, new String[i23]);
                if (qwiVarF2 != null) {
                    strP = lra.p(qwiVarF2.a, str8, qwiVarF2.b);
                } else {
                    strP = null;
                }
                if (strP == null) {
                    str10 = str36;
                } else {
                    str10 = strP;
                }
                String strE111 = kcgVar.e(gz1.Z, new String[0]);
                if (oa8Var != null) {
                    ea8 ea8VarA3 = oa8Var.a();
                    String bestPattern9 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("yMMMd");
                    bestPattern9.getClass();
                    strY = r0.y(ea8VarA3, bestPattern9);
                } else {
                    strY = null;
                }
                if (strY == null) {
                    str11 = str36;
                } else {
                    str11 = strY;
                }
                if (oa8Var != null) {
                    LocalDateTime localDateTime3 = oa8Var.q;
                    int hour3 = localDateTime3.getHour();
                    int minute3 = localDateTime3.getMinute();
                    SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("jmm"), uLocale2);
                    simpleDateFormat3.setTimeZone(TimeZone.GMT_ZONE);
                    str12 = simpleDateFormat3.format(new Date(((((long) hour3) * 60) + ((long) minute3)) * 60000));
                    str12.getClass();
                } else {
                    str12 = null;
                }
                if (str12 == null) {
                    str13 = str36;
                } else {
                    str13 = str12;
                }
                if (qwiVarF2 != null) {
                    strD = ry1.D("#" + (i21 / 60));
                } else {
                    strD = null;
                }
                if (strD == null) {
                    str14 = str36;
                } else {
                    str14 = strD;
                }
                ?? r3 = r42;
                List<ske> listQ7 = ql2.q1(r3, i57);
                arrayList11 = new ArrayList(rl2.t0(listQ7, 10));
                while (r3.hasNext()) {
                    arrayList11.add(new pke(skeVar.c, skeVar.a, null));
                }
                mx6 mx6VarH116 = ayc.h0(arrayList11);
                size9 = list2.size() - ql2.q1(r3, i57).size();
                numValueOf4 = Integer.valueOf(size9);
                if (size9 > 0) {
                    numValueOf4 = null;
                } else {
                    numValueOf4 = null;
                }
                if (numValueOf4 != null) {
                    int iIntValue13 = numValueOf4.intValue();
                    strC4 = kcgVar.c(gz1.p0, iIntValue13, kcgVar.b(iIntValue13));
                } else {
                    strC4 = null;
                }
                return new lke(bz1Var, nz1Var2, str7, z12, str38, tubVar, str39, str40, str24, str2, strA3, strE3, str3, str4, str5, mx6Var, strC7, mx6Var2, mx6Var3, str6, strE, hkeVar, ikeVar2, new oke(strD4, mx6VarH115, strE110, str10, strE111, str11, str13, str14, mx6VarH116, strC4), tkeVar, mx6VarH3, strA2, jkeVar, j2, z13, z14);
            }
            tubVar = tubVar2;
            str18 = null;
            if (str18 != null) {
            }
            if (str24 != null) {
                str24 = null;
            } else {
                str24 = null;
            }
            str2 = subVar.k;
            String strA7 = kcgVar.a(pw7VarN);
            String str43 = strConcat;
            String strE20 = kcgVar.e(gz1.A, new String[0]);
            if (qwiVarF2 != null) {
                String str44 = qwiVarF2.a;
                str4 = qwiVarF2.b;
                str3 = str44;
            } else {
                str3 = null;
                str4 = null;
            }
            if (i56 <= 0) {
                str2 = str2;
                str39 = str39;
                z14 = z14;
                strA = null;
            } else {
                if (h3jVar.b > 0) {
                    numValueOf = null;
                } else {
                    numValueOf = null;
                }
                i2 = i56 / 1440;
                strC = kcgVar.c(gz1.g0, i2, kcgVar.b(i2));
                if (i2 <= 0) {
                    strC = null;
                }
                if (numValueOf != null) {
                    String str45 = NumberFormat.getPercentInstance(uLocale).format(numValueOf.intValue() / 100.0f);
                    str45.getClass();
                    strE2 = kcgVar.e(gz1.D, str45);
                } else {
                    strE2 = null;
                }
                strA = kcgVar.a(ze0.M0(new String[]{strC, strE2}));
            }
            if (qwiVarF2 != null) {
                str5 = strA;
            } else {
                str5 = null;
            }
            if (z10 != 0) {
                listQ1 = ql2.q1(listN, 3);
            } else {
                listQ1 = listN;
            }
            mx6VarH0 = ayc.h0(listQ1);
            String strC17 = kcgVar.c(gz1.k0, r29.size(), new String[0]);
            mx6VarH1 = ayc.h0(r29);
            mx6VarH2 = ayc.h0(r46);
            int i510 = i56 / 1440;
            List list8 = listN;
            num = num3;
            String strC18 = kcgVar.c(gz1.l0, i510, kcgVar.b(i510));
            if (qwiVarF2 != null) {
                str6 = null;
            } else {
                str6 = null;
            }
            mx6 mx6VarH20 = ayc.h0(r42);
            if (r42.isEmpty()) {
                r1 = r42;
            } else {
                r1 = 0;
            }
            if (r1 != 0) {
                strA2 = kcgVar.a(ze0.M0(new String[]{kcgVar.e(gz1.a0, new String[0]), strE}));
            } else {
                strA2 = null;
            }
            arrayList4 = rubVar.k;
            i4 = rubVar.l;
            if (arrayList4 != null) {
                if (z7) {
                    str7 = strQ;
                    arrayList15 = null;
                    break;
                }
                str7 = strQ;
                arrayList15 = null;
                break;
                if (arrayList15 == null) {
                    arrayList16 = new ArrayList();
                    size11 = arrayList15.size();
                    i30 = 0;
                    while (true) {
                        mx6Var = mx6VarH0;
                        if (i30 < size11) {
                            break;
                            break;
                        }
                        obj5 = arrayList15.get(i30);
                        i30++;
                        if (((Number) obj5).intValue() > 0) {
                            arrayList16.add(obj5);
                        }
                        mx6VarH0 = mx6Var;
                    }
                    listM1 = ql2.m1(arrayList16);
                    List listO4 = bn1.O(1, 2, 3);
                    arrayList17 = new ArrayList(rl2.t0(listO4, 10));
                    it4 = listO4.iterator();
                    while (it4.hasNext()) {
                        size14 = ((listM1.size() * ((Number) it4.next()).intValue()) / 4) - 1;
                        if (size14 < 0) {
                            size14 = 0;
                        }
                        arrayList17.add(Integer.valueOf(((Number) listM1.get(size14)).intValue()));
                    }
                    arrayList18 = new ArrayList(i4);
                    i31 = 0;
                    while (i31 < i4) {
                        num2 = (Integer) ql2.N0(i31, arrayList15);
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                            if (iIntValue <= 0) {
                                i31 = i31;
                                i41 = 0;
                            } else {
                                if (arrayList17.isEmpty()) {
                                    i43 = 0;
                                } else {
                                    size13 = arrayList17.size();
                                    i42 = 0;
                                    i43 = 0;
                                    while (i42 < size13) {
                                        obj4 = arrayList17.get(i42);
                                        i42++;
                                        int i612 = size13;
                                        if (iIntValue <= ((Number) obj4).intValue()) {
                                        }
                                        size13 = i612;
                                    }
                                }
                                i41 = 1 + i43;
                            }
                        } else {
                            i31 = i31;
                            i41 = -1;
                        }
                        arrayList18.add(Integer.valueOf(i41));
                        i31++;
                        listM1 = listM1;
                    }
                    List list9 = listM1;
                    size12 = arrayList15.size();
                    i32 = -1;
                    u47Var = null;
                    i33 = 0;
                    i34 = 0;
                    while (i34 < size12) {
                        obj3 = arrayList15.get(i34);
                        i34++;
                        i38 = i33 + 1;
                        if (i33 >= 0) {
                            bn1.b0();
                            throw null;
                        }
                        if (((Number) obj3).intValue() > 0) {
                            arrayList21 = arrayList15;
                            if (i32 < 0) {
                                i40 = i33;
                            } else {
                                i40 = i32;
                            }
                            i39 = size12;
                            if (u47Var != null) {
                                arrayList22 = arrayList18;
                                if (i33 - i40 > u47Var.t - u47Var.q) {
                                }
                            } else {
                                arrayList22 = arrayList18;
                            }
                            u47Var = new u47(i40, i33, 1);
                        } else {
                            arrayList21 = arrayList15;
                            i39 = size12;
                            arrayList22 = arrayList18;
                            i40 = -1;
                        }
                        size12 = i39;
                        i33 = i38;
                        arrayList18 = arrayList22;
                        i32 = i40;
                        arrayList15 = arrayList21;
                    }
                    ArrayList arrayList37 = arrayList15;
                    ArrayList arrayList38 = arrayList18;
                    if (u47Var != null) {
                        u47Var = null;
                    } else {
                        u47Var = null;
                    }
                    int iP3 = ql2.p1(arrayList37);
                    int size111 = list9.size();
                    qwi qwiVarF11 = kcgVar.f(iP3);
                    str8 = str;
                    String strC19 = kcgVar.c(gz1.m0, size111, lra.p(qwiVarF11.a, str8, qwiVarF11.b), kcgVar.b(size111));
                    if (num == null) {
                        strC5 = null;
                    } else {
                        if (num.intValue() < 3) {
                            num = null;
                        }
                        if (num != null) {
                            int iIntValue14 = num.intValue();
                            strC5 = kcgVar.c(gz1.n0, iIntValue14, kcgVar.b(iIntValue14));
                        } else {
                            strC5 = null;
                        }
                    }
                    mx6 mx6VarH117 = ayc.h0(arrayList38);
                    mx6 mx6VarH118 = ayc.h0(bn1.O(kcgVar.e(gz1.T, new String[0]), kcgVar.e(gz1.U, new String[0])));
                    u47 u47Var4 = new u47(1, 12, 1);
                    arrayList19 = new ArrayList(rl2.t0(u47Var4, 10));
                    it5 = u47Var4.iterator();
                    while (true) {
                        t47Var2 = (t47) it5;
                        if (t47Var2.u) {
                            break;
                            break;
                        }
                        arrayList19.add(r0.y(new ea8(2026, t47Var2.nextInt(), 1), "LLLLL"));
                        it5 = it5;
                        mx6VarH1 = mx6VarH1;
                    }
                    mx6Var2 = mx6VarH1;
                    mx6 mx6VarH119 = ayc.h0(arrayList19);
                    if (i4 > 365) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        i35 = 29;
                    } else {
                        i35 = 28;
                    }
                    listO = bn1.O(31, Integer.valueOf(i35), 31, 30, 31, 30, 31, 31, 30, 31, 30, 31);
                    numValueOf5 = 0;
                    iT0 = rl2.t0(listO, 9);
                    if (iT0 == 0) {
                        listN2 = bn1.N(numValueOf5);
                    } else {
                        arrayList20 = new ArrayList(iT0 + 1);
                        arrayList20.add(numValueOf5);
                        it6 = listO.iterator();
                        while (it6.hasNext()) {
                            numValueOf5 = Integer.valueOf(numValueOf5.intValue() + ((Number) it6.next()).intValue());
                            arrayList20.add(numValueOf5);
                        }
                        listN2 = arrayList20;
                    }
                    mx6 mx6VarH120 = ayc.h0(ql2.H0(listN2));
                    if (u47Var != null) {
                        i36 = u47Var.q;
                        i37 = u47Var.t;
                    } else {
                        i36 = -1;
                        i37 = -1;
                    }
                    hkeVar = new hke(strC19, strC5, mx6VarH117, mx6VarH118, mx6VarH119, mx6VarH120, i36, i37);
                }
                listQ2 = ql2.q1(rubVar.j, 7);
                if (listQ2.size() >= 4) {
                    list = listQ2;
                } else {
                    list = null;
                }
                if (list == null) {
                    i6 = 7;
                    uLocale2 = uLocale;
                    mx6Var3 = mx6VarH2;
                    ikeVar = null;
                } else {
                    t47Var = (t47) bn1.E(list).iterator();
                    if (!t47Var.u) {
                        w46.b();
                        return null;
                    }
                    iNextInt = t47Var.nextInt();
                    if (t47Var.u) {
                        i6 = 7;
                    } else {
                        i5 = ((c0d) list.get(iNextInt)).c;
                        i6 = 7;
                        while (true) {
                            iNextInt2 = t47Var.nextInt();
                            i7 = ((c0d) list.get(iNextInt2)).c;
                            if (i5 < i7) {
                                iNextInt = iNextInt2;
                            } else {
                                i7 = i5;
                            }
                            if (!t47Var.u) {
                                break;
                                break;
                            }
                            i5 = i7;
                            i6 = i6;
                            nz1Var = nz1Var;
                            i56 = i56;
                            mx6VarH2 = mx6VarH2;
                            gz1Var = gz1Var;
                            str6 = str6;
                            uLocale = uLocale;
                        }
                    }
                    List listN6 = bn1.N(list.get(iNextInt));
                    arrayList5 = new ArrayList();
                    it = list.iterator();
                    i8 = 0;
                    while (it.hasNext()) {
                        it2 = it;
                        next = it2.next();
                        i13 = i8 + 1;
                        if (i8 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        if (i8 != iNextInt) {
                            arrayList5.add(next);
                        }
                        it = it2;
                        i8 = i13;
                    }
                    arrayListF1 = ql2.f1(listN6, arrayList5);
                    String strE112 = kcgVar.e(gz1.V, new String[0]);
                    int size27 = arrayListF1.size();
                    uLocale2 = uLocale;
                    i9 = 0;
                    i10 = 0;
                    while (i9 < size) {
                        Object obj1114 = arrayListF1.get(i9);
                        i9++;
                        i10 += ((c0d) obj1114).c;
                    }
                    String strB8 = kcgVar.b(size27);
                    qwi qwiVarF12 = kcgVar.f(i10);
                    String strC110 = kcgVar.c(gz1.o0, size27, strB8, lra.p(qwiVarF12.a, str8, qwiVarF12.b));
                    arrayList6 = new ArrayList(rl2.t0(arrayListF1, 10));
                    i11 = 0;
                    while (i11 < size2) {
                        Object obj1115 = arrayListF1.get(i11);
                        i11++;
                        arrayList6.add(((c0d) obj1115).a);
                    }
                    mx6 mx6VarH1110 = ayc.h0(arrayList6);
                    mx6Var3 = mx6VarH2;
                    arrayList7 = new ArrayList(rl2.t0(arrayListF1, 10));
                    size3 = arrayListF1.size();
                    i12 = 0;
                    while (i12 < size3) {
                        Object obj1116 = arrayListF1.get(i12);
                        i12++;
                        ArrayList arrayList39 = arrayListF1;
                        str9 = ((c0d) obj1116).b;
                        if (str9 == null) {
                            str9 = str36;
                        }
                        arrayList7.add(str9);
                        arrayListF1 = arrayList39;
                    }
                    ikeVar = new ike(strE112, strC110, mx6VarH1110, ayc.h0(arrayList7));
                }
                arrayList8 = rubVar.m;
                if (!z7) {
                    arrayList8 = null;
                    break;
                }
                arrayList8 = null;
                break;
                if (arrayList8 == null) {
                    ikeVar2 = ikeVar;
                    tkeVar = null;
                } else {
                    size4 = arrayList8.size();
                    i14 = 0;
                    i15 = 0;
                    while (i15 < size4) {
                        Object obj1117 = arrayList8.get(i15);
                        i15++;
                        i14 += ((wu3) obj1117).d;
                    }
                    size5 = arrayList8.size();
                    i16 = 0;
                    i17 = 0;
                    while (i17 < size5) {
                        Object obj1118 = arrayList8.get(i17);
                        i17++;
                        i16 += ((wu3) obj1118).e;
                        ikeVar = ikeVar;
                    }
                    ikeVar2 = ikeVar;
                    String strE113 = kcgVar.e(gz1.b0, new String[0]);
                    ea8 ea8Var8 = ((wu3) ql2.K0(arrayList8)).a;
                    ea8 ea8Var9 = ((wu3) ql2.S0(arrayList8)).a;
                    i18 = i14;
                    String bestPattern10 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                    bestPattern10.getClass();
                    String strY8 = r0.y(ea8Var8, bestPattern10);
                    String bestPattern11 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                    bestPattern11.getClass();
                    String strE114 = kcgVar.e(gz1.c0, strY8, r0.y(ea8Var9, bestPattern11));
                    size6 = arrayList8.size();
                    iB = 0;
                    i19 = 0;
                    while (i19 < size6) {
                        Object obj1119 = arrayList8.get(i19);
                        i19++;
                        iB += ((wu3) obj1119).b();
                    }
                    String strE115 = kcgVar.e(gz1.d0, kcgVar.b(iB / 60), kcgVar.b(iB % 60));
                    int size28 = arrayList8.size();
                    String strC111 = kcgVar.c(gz1.q0, size28, kcgVar.b(size28));
                    numValueOf2 = Integer.valueOf(i18);
                    if (i18 <= 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        int iIntValue15 = numValueOf2.intValue();
                        strC2 = kcgVar.c(gz1.r0, iIntValue15, kcgVar.b(iIntValue15));
                    } else {
                        strC2 = null;
                    }
                    numValueOf3 = Integer.valueOf(i16);
                    if (i16 <= 0) {
                        numValueOf3 = null;
                    }
                    if (numValueOf3 != null) {
                        int iIntValue16 = numValueOf3.intValue();
                        strC3 = kcgVar.c(gz1Var, iIntValue16, kcgVar.b(iIntValue16));
                    } else {
                        strC3 = null;
                    }
                    arrayList9 = new ArrayList(rl2.t0(arrayList8, 10));
                    size7 = arrayList8.size();
                    while (i20 < size7) {
                        wu3 wu3Var4 = (wu3) arrayList8.get(i20);
                        arrayList9.add(new uke(wu3Var4.b, wu3Var4.c, r0.y(wu3Var4.a, "EEEEE")));
                        size7 = size7;
                    }
                    tkeVar = new tke(strE113, strE114, strE115, strC111, strC2, strC3, ayc.h0(arrayList9), ayc.h0(ql2.q1(rubVar.i, 3)));
                }
                es9Var = rubVar.n;
                if (es9Var == null) {
                    i21 = i56;
                    bz1Var = bz1Var2;
                    nz1Var2 = nz1Var;
                    jkeVar = null;
                } else {
                    if (z7) {
                        es9Var = null;
                    } else {
                        es9Var = null;
                    }
                    if (es9Var != null) {
                        map = es9Var.c;
                        ea8Var = es9Var.a;
                        eu3.Companion.getClass();
                        iA = ia8.a(ea8Var, tl8.I(ea8Var, 1, eu3.b));
                        firstDayOfWeek = Calendar.getInstance((ULocale) r0.t).getFirstDayOfWeek();
                        if (firstDayOfWeek == 1) {
                            i24 = i6;
                        } else {
                            i24 = firstDayOfWeek - 1;
                        }
                        arrayList12 = new ArrayList(iA);
                        i25 = 0;
                        while (i25 < iA) {
                            eu3.Companion.getClass();
                            int i613 = i24;
                            ea8VarI = tl8.I(ea8Var, i25, eu3.a);
                            int i614 = i25 + 1;
                            nz1 nz1Var11 = nz1Var;
                            cs9Var = (cs9) map.get(Integer.valueOf(i614));
                            Map map8 = map;
                            int i615 = i56;
                            String strB9 = kcgVar.b(i614);
                            if (cs9Var != null) {
                                str17 = cs9Var.a;
                                z3 = true;
                            } else {
                                z3 = false;
                                str17 = null;
                            }
                            bz1 bz1Var7 = bz1Var2;
                            if (ea8VarI.compareTo(es9Var.b) > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            arrayList12.add(new kke(strB9, str17, z3, z4));
                            i24 = i613;
                            map = map8;
                            nz1Var = nz1Var11;
                            i56 = i615;
                            i25 = i614;
                            bz1Var2 = bz1Var7;
                        }
                        Map map9 = map;
                        nz1 nz1Var12 = nz1Var;
                        i21 = i56;
                        bz1Var = bz1Var2;
                        int iC4 = ez1.C(ea8Var.b());
                        eu3.Companion.getClass();
                        ea8VarZ = tl8.z(ea8Var, ((iC4 - i24) + 7) % 7, eu3.a);
                        it3 = map9.values().iterator();
                        i26 = 0;
                        while (it3.hasNext()) {
                            i26 += ((cs9) it3.next()).b;
                        }
                        qwi qwiVarF13 = kcgVar.f(i26);
                        String strY9 = r0.y(ea8Var, "LLLL");
                        String strValueOf4 = String.valueOf(ea8Var.q.getYear());
                        String strA8 = kcgVar.a(bn1.O(kcgVar.e(gz1.e0, kcgVar.b(map9.size()), kcgVar.b(iA)), lra.p(qwiVarF13.a, str8, qwiVarF13.b)));
                        i27 = i6;
                        arrayList13 = new ArrayList(i27);
                        while (i28 < i27) {
                            eu3.Companion.getClass();
                            arrayList13.add(ztkVar3.y(tl8.I(ea8VarZ, i28, eu3.a), "EEEEE"));
                        }
                        mx6 mx6VarH1111 = ayc.h0(arrayList13);
                        int iA5 = ia8.a(ea8VarZ, ea8Var);
                        mx6 mx6VarH1112 = ayc.h0(arrayList12);
                        arrayList14 = new ArrayList();
                        size10 = arrayList12.size();
                        i29 = 0;
                        while (i29 < size10) {
                            Object obj11110 = arrayList12.get(i29);
                            i29++;
                            str16 = ((kke) obj11110).c;
                            if (str16 != null) {
                                arrayList14.add(str16);
                            }
                        }
                        nz1Var2 = nz1Var12;
                        jkeVar = new jke(strY9, strValueOf4, strA8, mx6VarH1111, iA5, mx6VarH1112, ayc.h0(ql2.y1(ql2.C1(arrayList14))));
                    } else {
                        i21 = i56;
                        bz1Var = bz1Var2;
                        nz1Var2 = nz1Var;
                        jkeVar = null;
                    }
                }
                String strD5 = kcgVar.d(kz1Var);
                pw7VarW = bn1.w();
                arrayList10 = new ArrayList();
                while (r3.hasNext()) {
                    pkeVar3 = pkeVar;
                    if (!e77.i((pke) obj19, pkeVar3)) {
                        arrayList10.add(obj19);
                    }
                    pkeVar = pkeVar3;
                }
                pkeVar2 = pkeVar;
                size8 = arrayList10.size();
                i22 = 0;
                while (i22 < size8) {
                    Object obj23 = arrayList10.get(i22);
                    i22++;
                    pke pkeVar8 = (pke) obj23;
                    str15 = pkeVar8.c;
                    strM = pkeVar8.a;
                    if (str15 != null) {
                        strM = cg5.m(strM, str8, str15);
                    }
                    pw7VarW.add(new pke(strM, pkeVar8.b, null));
                }
                gkeVar = (gke) ql2.M0(r29);
                if (gkeVar != null) {
                    i23 = 0;
                    pw7VarW.add(new pke(gkeVar.a, kcgVar.e(gz1.W, new String[0]), null));
                } else {
                    i23 = 0;
                }
                if (pkeVar2 != null) {
                    pw7VarW.add(new pke(pkeVar2.a, kcgVar.e(gz1.X, new String[i23]), null));
                }
                mx6 mx6VarH1113 = ayc.h0(bn1.n(pw7VarW));
                String strE116 = kcgVar.e(gz1.Y, new String[i23]);
                if (qwiVarF2 != null) {
                    strP = lra.p(qwiVarF2.a, str8, qwiVarF2.b);
                } else {
                    strP = null;
                }
                if (strP == null) {
                    str10 = str36;
                } else {
                    str10 = strP;
                }
                String strE117 = kcgVar.e(gz1.Z, new String[0]);
                if (oa8Var != null) {
                    ea8 ea8VarA4 = oa8Var.a();
                    String bestPattern12 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("yMMMd");
                    bestPattern12.getClass();
                    strY = r0.y(ea8VarA4, bestPattern12);
                } else {
                    strY = null;
                }
                if (strY == null) {
                    str11 = str36;
                } else {
                    str11 = strY;
                }
                if (oa8Var != null) {
                    LocalDateTime localDateTime4 = oa8Var.q;
                    int hour4 = localDateTime4.getHour();
                    int minute4 = localDateTime4.getMinute();
                    SimpleDateFormat simpleDateFormat4 = new SimpleDateFormat(DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("jmm"), uLocale2);
                    simpleDateFormat4.setTimeZone(TimeZone.GMT_ZONE);
                    str12 = simpleDateFormat4.format(new Date(((((long) hour4) * 60) + ((long) minute4)) * 60000));
                    str12.getClass();
                } else {
                    str12 = null;
                }
                if (str12 == null) {
                    str13 = str36;
                } else {
                    str13 = str12;
                }
                if (qwiVarF2 != null) {
                    strD = ry1.D("#" + (i21 / 60));
                } else {
                    strD = null;
                }
                if (strD == null) {
                    str14 = str36;
                } else {
                    str14 = strD;
                }
                ?? r4 = r42;
                List<ske> listQ8 = ql2.q1(r4, i57);
                arrayList11 = new ArrayList(rl2.t0(listQ8, 10));
                while (r3.hasNext()) {
                    arrayList11.add(new pke(skeVar.c, skeVar.a, null));
                }
                mx6 mx6VarH1114 = ayc.h0(arrayList11);
                size9 = list2.size() - ql2.q1(r4, i57).size();
                numValueOf4 = Integer.valueOf(size9);
                if (size9 > 0) {
                    numValueOf4 = null;
                } else {
                    numValueOf4 = null;
                }
                if (numValueOf4 != null) {
                    int iIntValue17 = numValueOf4.intValue();
                    strC4 = kcgVar.c(gz1.p0, iIntValue17, kcgVar.b(iIntValue17));
                } else {
                    strC4 = null;
                }
                return new lke(bz1Var, nz1Var2, str7, z12, str38, tubVar, str39, str43, str24, str2, strA7, strE20, str3, str4, str5, mx6Var, strC17, mx6Var2, mx6Var3, str6, strE, hkeVar, ikeVar2, new oke(strD5, mx6VarH1113, strE116, str10, strE117, str11, str13, str14, mx6VarH1114, strC4), tkeVar, mx6VarH20, strA2, jkeVar, j2, z13, z14);
            }
            str7 = strQ;
            mx6Var = mx6VarH0;
            str8 = str;
            mx6Var2 = mx6VarH1;
            hkeVar = null;
            listQ2 = ql2.q1(rubVar.j, 7);
            if (listQ2.size() >= 4) {
                list = listQ2;
            } else {
                list = null;
            }
            if (list == null) {
                i6 = 7;
                uLocale2 = uLocale;
                mx6Var3 = mx6VarH2;
                ikeVar = null;
            } else {
                t47Var = (t47) bn1.E(list).iterator();
                if (!t47Var.u) {
                    w46.b();
                    return null;
                }
                iNextInt = t47Var.nextInt();
                if (t47Var.u) {
                    i6 = 7;
                } else {
                    i5 = ((c0d) list.get(iNextInt)).c;
                    i6 = 7;
                    while (true) {
                        iNextInt2 = t47Var.nextInt();
                        i7 = ((c0d) list.get(iNextInt2)).c;
                        if (i5 < i7) {
                            iNextInt = iNextInt2;
                        } else {
                            i7 = i5;
                        }
                        if (!t47Var.u) {
                            break;
                            break;
                        }
                        i5 = i7;
                        i6 = i6;
                        nz1Var = nz1Var;
                        i56 = i56;
                        mx6VarH2 = mx6VarH2;
                        gz1Var = gz1Var;
                        str6 = str6;
                        uLocale = uLocale;
                    }
                }
                List listN7 = bn1.N(list.get(iNextInt));
                arrayList5 = new ArrayList();
                it = list.iterator();
                i8 = 0;
                while (it.hasNext()) {
                    it2 = it;
                    next = it2.next();
                    i13 = i8 + 1;
                    if (i8 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    if (i8 != iNextInt) {
                        arrayList5.add(next);
                    }
                    it = it2;
                    i8 = i13;
                }
                arrayListF1 = ql2.f1(listN7, arrayList5);
                String strE118 = kcgVar.e(gz1.V, new String[0]);
                int size29 = arrayListF1.size();
                uLocale2 = uLocale;
                i9 = 0;
                i10 = 0;
                while (i9 < size) {
                    Object obj11111 = arrayListF1.get(i9);
                    i9++;
                    i10 += ((c0d) obj11111).c;
                }
                String strB10 = kcgVar.b(size29);
                qwi qwiVarF14 = kcgVar.f(i10);
                String strC112 = kcgVar.c(gz1.o0, size29, strB10, lra.p(qwiVarF14.a, str8, qwiVarF14.b));
                arrayList6 = new ArrayList(rl2.t0(arrayListF1, 10));
                i11 = 0;
                while (i11 < size2) {
                    Object obj11112 = arrayListF1.get(i11);
                    i11++;
                    arrayList6.add(((c0d) obj11112).a);
                }
                mx6 mx6VarH1115 = ayc.h0(arrayList6);
                mx6Var3 = mx6VarH2;
                arrayList7 = new ArrayList(rl2.t0(arrayListF1, 10));
                size3 = arrayListF1.size();
                i12 = 0;
                while (i12 < size3) {
                    Object obj11113 = arrayListF1.get(i12);
                    i12++;
                    ArrayList arrayList310 = arrayListF1;
                    str9 = ((c0d) obj11113).b;
                    if (str9 == null) {
                        str9 = str36;
                    }
                    arrayList7.add(str9);
                    arrayListF1 = arrayList310;
                }
                ikeVar = new ike(strE118, strC112, mx6VarH1115, ayc.h0(arrayList7));
            }
            arrayList8 = rubVar.m;
            if (!z7) {
                arrayList8 = null;
                break;
            }
            arrayList8 = null;
            break;
            if (arrayList8 == null) {
                ikeVar2 = ikeVar;
                tkeVar = null;
            } else {
                size4 = arrayList8.size();
                i14 = 0;
                i15 = 0;
                while (i15 < size4) {
                    Object obj11114 = arrayList8.get(i15);
                    i15++;
                    i14 += ((wu3) obj11114).d;
                }
                size5 = arrayList8.size();
                i16 = 0;
                i17 = 0;
                while (i17 < size5) {
                    Object obj11115 = arrayList8.get(i17);
                    i17++;
                    i16 += ((wu3) obj11115).e;
                    ikeVar = ikeVar;
                }
                ikeVar2 = ikeVar;
                String strE119 = kcgVar.e(gz1.b0, new String[0]);
                ea8 ea8Var10 = ((wu3) ql2.K0(arrayList8)).a;
                ea8 ea8Var11 = ((wu3) ql2.S0(arrayList8)).a;
                i18 = i14;
                String bestPattern13 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                bestPattern13.getClass();
                String strY10 = r0.y(ea8Var10, bestPattern13);
                String bestPattern14 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                bestPattern14.getClass();
                String strE1110 = kcgVar.e(gz1.c0, strY10, r0.y(ea8Var11, bestPattern14));
                size6 = arrayList8.size();
                iB = 0;
                i19 = 0;
                while (i19 < size6) {
                    Object obj11116 = arrayList8.get(i19);
                    i19++;
                    iB += ((wu3) obj11116).b();
                }
                String strE1111 = kcgVar.e(gz1.d0, kcgVar.b(iB / 60), kcgVar.b(iB % 60));
                int size210 = arrayList8.size();
                String strC113 = kcgVar.c(gz1.q0, size210, kcgVar.b(size210));
                numValueOf2 = Integer.valueOf(i18);
                if (i18 <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    int iIntValue18 = numValueOf2.intValue();
                    strC2 = kcgVar.c(gz1.r0, iIntValue18, kcgVar.b(iIntValue18));
                } else {
                    strC2 = null;
                }
                numValueOf3 = Integer.valueOf(i16);
                if (i16 <= 0) {
                    numValueOf3 = null;
                }
                if (numValueOf3 != null) {
                    int iIntValue19 = numValueOf3.intValue();
                    strC3 = kcgVar.c(gz1Var, iIntValue19, kcgVar.b(iIntValue19));
                } else {
                    strC3 = null;
                }
                arrayList9 = new ArrayList(rl2.t0(arrayList8, 10));
                size7 = arrayList8.size();
                while (i20 < size7) {
                    wu3 wu3Var5 = (wu3) arrayList8.get(i20);
                    arrayList9.add(new uke(wu3Var5.b, wu3Var5.c, r0.y(wu3Var5.a, "EEEEE")));
                    size7 = size7;
                }
                tkeVar = new tke(strE119, strE1110, strE1111, strC113, strC2, strC3, ayc.h0(arrayList9), ayc.h0(ql2.q1(rubVar.i, 3)));
            }
            es9Var = rubVar.n;
            if (es9Var == null) {
                i21 = i56;
                bz1Var = bz1Var2;
                nz1Var2 = nz1Var;
                jkeVar = null;
            } else {
                if (z7) {
                    es9Var = null;
                } else {
                    es9Var = null;
                }
                if (es9Var != null) {
                    map = es9Var.c;
                    ea8Var = es9Var.a;
                    eu3.Companion.getClass();
                    iA = ia8.a(ea8Var, tl8.I(ea8Var, 1, eu3.b));
                    firstDayOfWeek = Calendar.getInstance((ULocale) r0.t).getFirstDayOfWeek();
                    if (firstDayOfWeek == 1) {
                        i24 = i6;
                    } else {
                        i24 = firstDayOfWeek - 1;
                    }
                    arrayList12 = new ArrayList(iA);
                    i25 = 0;
                    while (i25 < iA) {
                        eu3.Companion.getClass();
                        int i616 = i24;
                        ea8VarI = tl8.I(ea8Var, i25, eu3.a);
                        int i617 = i25 + 1;
                        nz1 nz1Var13 = nz1Var;
                        cs9Var = (cs9) map.get(Integer.valueOf(i617));
                        Map map10 = map;
                        int i618 = i56;
                        String strB11 = kcgVar.b(i617);
                        if (cs9Var != null) {
                            str17 = cs9Var.a;
                            z3 = true;
                        } else {
                            z3 = false;
                            str17 = null;
                        }
                        bz1 bz1Var8 = bz1Var2;
                        if (ea8VarI.compareTo(es9Var.b) > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        arrayList12.add(new kke(strB11, str17, z3, z4));
                        i24 = i616;
                        map = map10;
                        nz1Var = nz1Var13;
                        i56 = i618;
                        i25 = i617;
                        bz1Var2 = bz1Var8;
                    }
                    Map map11 = map;
                    nz1 nz1Var14 = nz1Var;
                    i21 = i56;
                    bz1Var = bz1Var2;
                    int iC5 = ez1.C(ea8Var.b());
                    eu3.Companion.getClass();
                    ea8VarZ = tl8.z(ea8Var, ((iC5 - i24) + 7) % 7, eu3.a);
                    it3 = map11.values().iterator();
                    i26 = 0;
                    while (it3.hasNext()) {
                        i26 += ((cs9) it3.next()).b;
                    }
                    qwi qwiVarF15 = kcgVar.f(i26);
                    String strY11 = r0.y(ea8Var, "LLLL");
                    String strValueOf5 = String.valueOf(ea8Var.q.getYear());
                    String strA9 = kcgVar.a(bn1.O(kcgVar.e(gz1.e0, kcgVar.b(map11.size()), kcgVar.b(iA)), lra.p(qwiVarF15.a, str8, qwiVarF15.b)));
                    i27 = i6;
                    arrayList13 = new ArrayList(i27);
                    while (i28 < i27) {
                        eu3.Companion.getClass();
                        arrayList13.add(ztkVar3.y(tl8.I(ea8VarZ, i28, eu3.a), "EEEEE"));
                    }
                    mx6 mx6VarH1116 = ayc.h0(arrayList13);
                    int iA6 = ia8.a(ea8VarZ, ea8Var);
                    mx6 mx6VarH1117 = ayc.h0(arrayList12);
                    arrayList14 = new ArrayList();
                    size10 = arrayList12.size();
                    i29 = 0;
                    while (i29 < size10) {
                        Object obj11117 = arrayList12.get(i29);
                        i29++;
                        str16 = ((kke) obj11117).c;
                        if (str16 != null) {
                            arrayList14.add(str16);
                        }
                    }
                    nz1Var2 = nz1Var14;
                    jkeVar = new jke(strY11, strValueOf5, strA9, mx6VarH1116, iA6, mx6VarH1117, ayc.h0(ql2.y1(ql2.C1(arrayList14))));
                } else {
                    i21 = i56;
                    bz1Var = bz1Var2;
                    nz1Var2 = nz1Var;
                    jkeVar = null;
                }
            }
            String strD6 = kcgVar.d(kz1Var);
            pw7VarW = bn1.w();
            arrayList10 = new ArrayList();
            while (r3.hasNext()) {
                pkeVar3 = pkeVar;
                if (!e77.i((pke) obj19, pkeVar3)) {
                    arrayList10.add(obj19);
                }
                pkeVar = pkeVar3;
            }
            pkeVar2 = pkeVar;
            size8 = arrayList10.size();
            i22 = 0;
            while (i22 < size8) {
                Object obj24 = arrayList10.get(i22);
                i22++;
                pke pkeVar9 = (pke) obj24;
                str15 = pkeVar9.c;
                strM = pkeVar9.a;
                if (str15 != null) {
                    strM = cg5.m(strM, str8, str15);
                }
                pw7VarW.add(new pke(strM, pkeVar9.b, null));
            }
            gkeVar = (gke) ql2.M0(r29);
            if (gkeVar != null) {
                i23 = 0;
                pw7VarW.add(new pke(gkeVar.a, kcgVar.e(gz1.W, new String[0]), null));
            } else {
                i23 = 0;
            }
            if (pkeVar2 != null) {
                pw7VarW.add(new pke(pkeVar2.a, kcgVar.e(gz1.X, new String[i23]), null));
            }
            mx6 mx6VarH1118 = ayc.h0(bn1.n(pw7VarW));
            String strE1112 = kcgVar.e(gz1.Y, new String[i23]);
            if (qwiVarF2 != null) {
                strP = lra.p(qwiVarF2.a, str8, qwiVarF2.b);
            } else {
                strP = null;
            }
            if (strP == null) {
                str10 = str36;
            } else {
                str10 = strP;
            }
            String strE1113 = kcgVar.e(gz1.Z, new String[0]);
            if (oa8Var != null) {
                ea8 ea8VarA5 = oa8Var.a();
                String bestPattern15 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("yMMMd");
                bestPattern15.getClass();
                strY = r0.y(ea8VarA5, bestPattern15);
            } else {
                strY = null;
            }
            if (strY == null) {
                str11 = str36;
            } else {
                str11 = strY;
            }
            if (oa8Var != null) {
                LocalDateTime localDateTime5 = oa8Var.q;
                int hour5 = localDateTime5.getHour();
                int minute5 = localDateTime5.getMinute();
                SimpleDateFormat simpleDateFormat5 = new SimpleDateFormat(DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("jmm"), uLocale2);
                simpleDateFormat5.setTimeZone(TimeZone.GMT_ZONE);
                str12 = simpleDateFormat5.format(new Date(((((long) hour5) * 60) + ((long) minute5)) * 60000));
                str12.getClass();
            } else {
                str12 = null;
            }
            if (str12 == null) {
                str13 = str36;
            } else {
                str13 = str12;
            }
            if (qwiVarF2 != null) {
                strD = ry1.D("#" + (i21 / 60));
            } else {
                strD = null;
            }
            if (strD == null) {
                str14 = str36;
            } else {
                str14 = strD;
            }
            ?? r5 = r42;
            List<ske> listQ9 = ql2.q1(r5, i57);
            arrayList11 = new ArrayList(rl2.t0(listQ9, 10));
            while (r3.hasNext()) {
                arrayList11.add(new pke(skeVar.c, skeVar.a, null));
            }
            mx6 mx6VarH1119 = ayc.h0(arrayList11);
            size9 = list2.size() - ql2.q1(r5, i57).size();
            numValueOf4 = Integer.valueOf(size9);
            if (size9 > 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = null;
            }
            if (numValueOf4 != null) {
                int iIntValue110 = numValueOf4.intValue();
                strC4 = kcgVar.c(gz1.p0, iIntValue110, kcgVar.b(iIntValue110));
            } else {
                strC4 = null;
            }
            return new lke(bz1Var, nz1Var2, str7, z12, str38, tubVar, str39, str43, str24, str2, strA7, strE20, str3, str4, str5, mx6Var, strC17, mx6Var2, mx6Var3, str6, strE, hkeVar, ikeVar2, new oke(strD6, mx6VarH1118, strE1112, str10, strE1113, str11, str13, str14, mx6VarH1119, strC4), tkeVar, mx6VarH20, strA2, jkeVar, j2, z13, z14);
        }
        tubVar = tubVar2;
        if (str24 != null) {
            str24 = null;
        } else {
            str24 = null;
        }
        str2 = subVar.k;
        String strA10 = kcgVar.a(pw7VarN);
        String str46 = strConcat;
        String strE21 = kcgVar.e(gz1.A, new String[0]);
        if (qwiVarF2 != null) {
            String str47 = qwiVarF2.a;
            str4 = qwiVarF2.b;
            str3 = str47;
        } else {
            str3 = null;
            str4 = null;
        }
        if (i56 <= 0) {
            str2 = str2;
            str39 = str39;
            z14 = z14;
            strA = null;
        } else {
            if (h3jVar.b > 0) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            i2 = i56 / 1440;
            strC = kcgVar.c(gz1.g0, i2, kcgVar.b(i2));
            if (i2 <= 0) {
                strC = null;
            }
            if (numValueOf != null) {
                String str48 = NumberFormat.getPercentInstance(uLocale).format(numValueOf.intValue() / 100.0f);
                str48.getClass();
                strE2 = kcgVar.e(gz1.D, str48);
            } else {
                strE2 = null;
            }
            strA = kcgVar.a(ze0.M0(new String[]{strC, strE2}));
        }
        if (qwiVarF2 != null) {
            str5 = strA;
        } else {
            str5 = null;
        }
        if (z10 != 0) {
            listQ1 = ql2.q1(listN, 3);
        } else {
            listQ1 = listN;
        }
        mx6VarH0 = ayc.h0(listQ1);
        String strC114 = kcgVar.c(gz1.k0, r29.size(), new String[0]);
        mx6VarH1 = ayc.h0(r29);
        mx6VarH2 = ayc.h0(r46);
        int i511 = i56 / 1440;
        List list10 = listN;
        num = num3;
        String strC115 = kcgVar.c(gz1.l0, i511, kcgVar.b(i511));
        if (qwiVarF2 != null) {
            str6 = null;
        } else {
            str6 = null;
        }
        mx6 mx6VarH21 = ayc.h0(r42);
        if (r42.isEmpty()) {
            r1 = r42;
        } else {
            r1 = 0;
        }
        if (r1 != 0) {
            strA2 = kcgVar.a(ze0.M0(new String[]{kcgVar.e(gz1.a0, new String[0]), strE}));
        } else {
            strA2 = null;
        }
        arrayList4 = rubVar.k;
        i4 = rubVar.l;
        if (arrayList4 != null) {
            if (z7) {
                str7 = strQ;
                arrayList15 = null;
                break;
            }
            str7 = strQ;
            arrayList15 = null;
            break;
            if (arrayList15 == null) {
                arrayList16 = new ArrayList();
                size11 = arrayList15.size();
                i30 = 0;
                while (true) {
                    mx6Var = mx6VarH0;
                    if (i30 < size11) {
                        break;
                        break;
                    }
                    obj5 = arrayList15.get(i30);
                    i30++;
                    if (((Number) obj5).intValue() > 0) {
                        arrayList16.add(obj5);
                    }
                    mx6VarH0 = mx6Var;
                }
                listM1 = ql2.m1(arrayList16);
                List listO5 = bn1.O(1, 2, 3);
                arrayList17 = new ArrayList(rl2.t0(listO5, 10));
                it4 = listO5.iterator();
                while (it4.hasNext()) {
                    size14 = ((listM1.size() * ((Number) it4.next()).intValue()) / 4) - 1;
                    if (size14 < 0) {
                        size14 = 0;
                    }
                    arrayList17.add(Integer.valueOf(((Number) listM1.get(size14)).intValue()));
                }
                arrayList18 = new ArrayList(i4);
                i31 = 0;
                while (i31 < i4) {
                    num2 = (Integer) ql2.N0(i31, arrayList15);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                        if (iIntValue <= 0) {
                            i31 = i31;
                            i41 = 0;
                        } else {
                            if (arrayList17.isEmpty()) {
                                i43 = 0;
                            } else {
                                size13 = arrayList17.size();
                                i42 = 0;
                                i43 = 0;
                                while (i42 < size13) {
                                    obj4 = arrayList17.get(i42);
                                    i42++;
                                    int i619 = size13;
                                    if (iIntValue <= ((Number) obj4).intValue()) {
                                    }
                                    size13 = i619;
                                }
                            }
                            i41 = 1 + i43;
                        }
                    } else {
                        i31 = i31;
                        i41 = -1;
                    }
                    arrayList18.add(Integer.valueOf(i41));
                    i31++;
                    listM1 = listM1;
                }
                List list11 = listM1;
                size12 = arrayList15.size();
                i32 = -1;
                u47Var = null;
                i33 = 0;
                i34 = 0;
                while (i34 < size12) {
                    obj3 = arrayList15.get(i34);
                    i34++;
                    i38 = i33 + 1;
                    if (i33 >= 0) {
                        bn1.b0();
                        throw null;
                    }
                    if (((Number) obj3).intValue() > 0) {
                        arrayList21 = arrayList15;
                        if (i32 < 0) {
                            i40 = i33;
                        } else {
                            i40 = i32;
                        }
                        i39 = size12;
                        if (u47Var != null) {
                            arrayList22 = arrayList18;
                            if (i33 - i40 > u47Var.t - u47Var.q) {
                            }
                        } else {
                            arrayList22 = arrayList18;
                        }
                        u47Var = new u47(i40, i33, 1);
                    } else {
                        arrayList21 = arrayList15;
                        i39 = size12;
                        arrayList22 = arrayList18;
                        i40 = -1;
                    }
                    size12 = i39;
                    i33 = i38;
                    arrayList18 = arrayList22;
                    i32 = i40;
                    arrayList15 = arrayList21;
                }
                ArrayList arrayList311 = arrayList15;
                ArrayList arrayList312 = arrayList18;
                if (u47Var != null) {
                    u47Var = null;
                } else {
                    u47Var = null;
                }
                int iP4 = ql2.p1(arrayList311);
                int size112 = list11.size();
                qwi qwiVarF16 = kcgVar.f(iP4);
                str8 = str;
                String strC116 = kcgVar.c(gz1.m0, size112, lra.p(qwiVarF16.a, str8, qwiVarF16.b), kcgVar.b(size112));
                if (num == null) {
                    strC5 = null;
                } else {
                    if (num.intValue() < 3) {
                        num = null;
                    }
                    if (num != null) {
                        int iIntValue111 = num.intValue();
                        strC5 = kcgVar.c(gz1.n0, iIntValue111, kcgVar.b(iIntValue111));
                    } else {
                        strC5 = null;
                    }
                }
                mx6 mx6VarH1120 = ayc.h0(arrayList312);
                mx6 mx6VarH1121 = ayc.h0(bn1.O(kcgVar.e(gz1.T, new String[0]), kcgVar.e(gz1.U, new String[0])));
                u47 u47Var5 = new u47(1, 12, 1);
                arrayList19 = new ArrayList(rl2.t0(u47Var5, 10));
                it5 = u47Var5.iterator();
                while (true) {
                    t47Var2 = (t47) it5;
                    if (t47Var2.u) {
                        break;
                        break;
                    }
                    arrayList19.add(r0.y(new ea8(2026, t47Var2.nextInt(), 1), "LLLLL"));
                    it5 = it5;
                    mx6VarH1 = mx6VarH1;
                }
                mx6Var2 = mx6VarH1;
                mx6 mx6VarH1122 = ayc.h0(arrayList19);
                if (i4 > 365) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    i35 = 29;
                } else {
                    i35 = 28;
                }
                listO = bn1.O(31, Integer.valueOf(i35), 31, 30, 31, 30, 31, 31, 30, 31, 30, 31);
                numValueOf5 = 0;
                iT0 = rl2.t0(listO, 9);
                if (iT0 == 0) {
                    listN2 = bn1.N(numValueOf5);
                } else {
                    arrayList20 = new ArrayList(iT0 + 1);
                    arrayList20.add(numValueOf5);
                    it6 = listO.iterator();
                    while (it6.hasNext()) {
                        numValueOf5 = Integer.valueOf(numValueOf5.intValue() + ((Number) it6.next()).intValue());
                        arrayList20.add(numValueOf5);
                    }
                    listN2 = arrayList20;
                }
                mx6 mx6VarH121 = ayc.h0(ql2.H0(listN2));
                if (u47Var != null) {
                    i36 = u47Var.q;
                    i37 = u47Var.t;
                } else {
                    i36 = -1;
                    i37 = -1;
                }
                hkeVar = new hke(strC116, strC5, mx6VarH1120, mx6VarH1121, mx6VarH1122, mx6VarH121, i36, i37);
            }
            listQ2 = ql2.q1(rubVar.j, 7);
            if (listQ2.size() >= 4) {
                list = listQ2;
            } else {
                list = null;
            }
            if (list == null) {
                i6 = 7;
                uLocale2 = uLocale;
                mx6Var3 = mx6VarH2;
                ikeVar = null;
            } else {
                t47Var = (t47) bn1.E(list).iterator();
                if (!t47Var.u) {
                    w46.b();
                    return null;
                }
                iNextInt = t47Var.nextInt();
                if (t47Var.u) {
                    i6 = 7;
                } else {
                    i5 = ((c0d) list.get(iNextInt)).c;
                    i6 = 7;
                    while (true) {
                        iNextInt2 = t47Var.nextInt();
                        i7 = ((c0d) list.get(iNextInt2)).c;
                        if (i5 < i7) {
                            iNextInt = iNextInt2;
                        } else {
                            i7 = i5;
                        }
                        if (!t47Var.u) {
                            break;
                            break;
                        }
                        i5 = i7;
                        i6 = i6;
                        nz1Var = nz1Var;
                        i56 = i56;
                        mx6VarH2 = mx6VarH2;
                        gz1Var = gz1Var;
                        str6 = str6;
                        uLocale = uLocale;
                    }
                }
                List listN8 = bn1.N(list.get(iNextInt));
                arrayList5 = new ArrayList();
                it = list.iterator();
                i8 = 0;
                while (it.hasNext()) {
                    it2 = it;
                    next = it2.next();
                    i13 = i8 + 1;
                    if (i8 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    if (i8 != iNextInt) {
                        arrayList5.add(next);
                    }
                    it = it2;
                    i8 = i13;
                }
                arrayListF1 = ql2.f1(listN8, arrayList5);
                String strE1114 = kcgVar.e(gz1.V, new String[0]);
                int size211 = arrayListF1.size();
                uLocale2 = uLocale;
                i9 = 0;
                i10 = 0;
                while (i9 < size) {
                    Object obj11118 = arrayListF1.get(i9);
                    i9++;
                    i10 += ((c0d) obj11118).c;
                }
                String strB12 = kcgVar.b(size211);
                qwi qwiVarF17 = kcgVar.f(i10);
                String strC117 = kcgVar.c(gz1.o0, size211, strB12, lra.p(qwiVarF17.a, str8, qwiVarF17.b));
                arrayList6 = new ArrayList(rl2.t0(arrayListF1, 10));
                i11 = 0;
                while (i11 < size2) {
                    Object obj11119 = arrayListF1.get(i11);
                    i11++;
                    arrayList6.add(((c0d) obj11119).a);
                }
                mx6 mx6VarH11110 = ayc.h0(arrayList6);
                mx6Var3 = mx6VarH2;
                arrayList7 = new ArrayList(rl2.t0(arrayListF1, 10));
                size3 = arrayListF1.size();
                i12 = 0;
                while (i12 < size3) {
                    Object obj111110 = arrayListF1.get(i12);
                    i12++;
                    ArrayList arrayList313 = arrayListF1;
                    str9 = ((c0d) obj111110).b;
                    if (str9 == null) {
                        str9 = str36;
                    }
                    arrayList7.add(str9);
                    arrayListF1 = arrayList313;
                }
                ikeVar = new ike(strE1114, strC117, mx6VarH11110, ayc.h0(arrayList7));
            }
            arrayList8 = rubVar.m;
            if (!z7) {
                arrayList8 = null;
                break;
            }
            arrayList8 = null;
            break;
            if (arrayList8 == null) {
                ikeVar2 = ikeVar;
                tkeVar = null;
            } else {
                size4 = arrayList8.size();
                i14 = 0;
                i15 = 0;
                while (i15 < size4) {
                    Object obj111111 = arrayList8.get(i15);
                    i15++;
                    i14 += ((wu3) obj111111).d;
                }
                size5 = arrayList8.size();
                i16 = 0;
                i17 = 0;
                while (i17 < size5) {
                    Object obj111112 = arrayList8.get(i17);
                    i17++;
                    i16 += ((wu3) obj111112).e;
                    ikeVar = ikeVar;
                }
                ikeVar2 = ikeVar;
                String strE1115 = kcgVar.e(gz1.b0, new String[0]);
                ea8 ea8Var12 = ((wu3) ql2.K0(arrayList8)).a;
                ea8 ea8Var13 = ((wu3) ql2.S0(arrayList8)).a;
                i18 = i14;
                String bestPattern16 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                bestPattern16.getClass();
                String strY12 = r0.y(ea8Var12, bestPattern16);
                String bestPattern17 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
                bestPattern17.getClass();
                String strE1116 = kcgVar.e(gz1.c0, strY12, r0.y(ea8Var13, bestPattern17));
                size6 = arrayList8.size();
                iB = 0;
                i19 = 0;
                while (i19 < size6) {
                    Object obj111113 = arrayList8.get(i19);
                    i19++;
                    iB += ((wu3) obj111113).b();
                }
                String strE1117 = kcgVar.e(gz1.d0, kcgVar.b(iB / 60), kcgVar.b(iB % 60));
                int size212 = arrayList8.size();
                String strC118 = kcgVar.c(gz1.q0, size212, kcgVar.b(size212));
                numValueOf2 = Integer.valueOf(i18);
                if (i18 <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    int iIntValue112 = numValueOf2.intValue();
                    strC2 = kcgVar.c(gz1.r0, iIntValue112, kcgVar.b(iIntValue112));
                } else {
                    strC2 = null;
                }
                numValueOf3 = Integer.valueOf(i16);
                if (i16 <= 0) {
                    numValueOf3 = null;
                }
                if (numValueOf3 != null) {
                    int iIntValue113 = numValueOf3.intValue();
                    strC3 = kcgVar.c(gz1Var, iIntValue113, kcgVar.b(iIntValue113));
                } else {
                    strC3 = null;
                }
                arrayList9 = new ArrayList(rl2.t0(arrayList8, 10));
                size7 = arrayList8.size();
                while (i20 < size7) {
                    wu3 wu3Var6 = (wu3) arrayList8.get(i20);
                    arrayList9.add(new uke(wu3Var6.b, wu3Var6.c, r0.y(wu3Var6.a, "EEEEE")));
                    size7 = size7;
                }
                tkeVar = new tke(strE1115, strE1116, strE1117, strC118, strC2, strC3, ayc.h0(arrayList9), ayc.h0(ql2.q1(rubVar.i, 3)));
            }
            es9Var = rubVar.n;
            if (es9Var == null) {
                i21 = i56;
                bz1Var = bz1Var2;
                nz1Var2 = nz1Var;
                jkeVar = null;
            } else {
                if (z7) {
                    es9Var = null;
                } else {
                    es9Var = null;
                }
                if (es9Var != null) {
                    map = es9Var.c;
                    ea8Var = es9Var.a;
                    eu3.Companion.getClass();
                    iA = ia8.a(ea8Var, tl8.I(ea8Var, 1, eu3.b));
                    firstDayOfWeek = Calendar.getInstance((ULocale) r0.t).getFirstDayOfWeek();
                    if (firstDayOfWeek == 1) {
                        i24 = i6;
                    } else {
                        i24 = firstDayOfWeek - 1;
                    }
                    arrayList12 = new ArrayList(iA);
                    i25 = 0;
                    while (i25 < iA) {
                        eu3.Companion.getClass();
                        int i6110 = i24;
                        ea8VarI = tl8.I(ea8Var, i25, eu3.a);
                        int i6111 = i25 + 1;
                        nz1 nz1Var15 = nz1Var;
                        cs9Var = (cs9) map.get(Integer.valueOf(i6111));
                        Map map12 = map;
                        int i6112 = i56;
                        String strB13 = kcgVar.b(i6111);
                        if (cs9Var != null) {
                            str17 = cs9Var.a;
                            z3 = true;
                        } else {
                            z3 = false;
                            str17 = null;
                        }
                        bz1 bz1Var9 = bz1Var2;
                        if (ea8VarI.compareTo(es9Var.b) > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        arrayList12.add(new kke(strB13, str17, z3, z4));
                        i24 = i6110;
                        map = map12;
                        nz1Var = nz1Var15;
                        i56 = i6112;
                        i25 = i6111;
                        bz1Var2 = bz1Var9;
                    }
                    Map map13 = map;
                    nz1 nz1Var16 = nz1Var;
                    i21 = i56;
                    bz1Var = bz1Var2;
                    int iC6 = ez1.C(ea8Var.b());
                    eu3.Companion.getClass();
                    ea8VarZ = tl8.z(ea8Var, ((iC6 - i24) + 7) % 7, eu3.a);
                    it3 = map13.values().iterator();
                    i26 = 0;
                    while (it3.hasNext()) {
                        i26 += ((cs9) it3.next()).b;
                    }
                    qwi qwiVarF18 = kcgVar.f(i26);
                    String strY13 = r0.y(ea8Var, "LLLL");
                    String strValueOf6 = String.valueOf(ea8Var.q.getYear());
                    String strA11 = kcgVar.a(bn1.O(kcgVar.e(gz1.e0, kcgVar.b(map13.size()), kcgVar.b(iA)), lra.p(qwiVarF18.a, str8, qwiVarF18.b)));
                    i27 = i6;
                    arrayList13 = new ArrayList(i27);
                    while (i28 < i27) {
                        eu3.Companion.getClass();
                        arrayList13.add(ztkVar3.y(tl8.I(ea8VarZ, i28, eu3.a), "EEEEE"));
                    }
                    mx6 mx6VarH11111 = ayc.h0(arrayList13);
                    int iA7 = ia8.a(ea8VarZ, ea8Var);
                    mx6 mx6VarH11112 = ayc.h0(arrayList12);
                    arrayList14 = new ArrayList();
                    size10 = arrayList12.size();
                    i29 = 0;
                    while (i29 < size10) {
                        Object obj111114 = arrayList12.get(i29);
                        i29++;
                        str16 = ((kke) obj111114).c;
                        if (str16 != null) {
                            arrayList14.add(str16);
                        }
                    }
                    nz1Var2 = nz1Var16;
                    jkeVar = new jke(strY13, strValueOf6, strA11, mx6VarH11111, iA7, mx6VarH11112, ayc.h0(ql2.y1(ql2.C1(arrayList14))));
                } else {
                    i21 = i56;
                    bz1Var = bz1Var2;
                    nz1Var2 = nz1Var;
                    jkeVar = null;
                }
            }
            String strD7 = kcgVar.d(kz1Var);
            pw7VarW = bn1.w();
            arrayList10 = new ArrayList();
            while (r3.hasNext()) {
                pkeVar3 = pkeVar;
                if (!e77.i((pke) obj19, pkeVar3)) {
                    arrayList10.add(obj19);
                }
                pkeVar = pkeVar3;
            }
            pkeVar2 = pkeVar;
            size8 = arrayList10.size();
            i22 = 0;
            while (i22 < size8) {
                Object obj25 = arrayList10.get(i22);
                i22++;
                pke pkeVar10 = (pke) obj25;
                str15 = pkeVar10.c;
                strM = pkeVar10.a;
                if (str15 != null) {
                    strM = cg5.m(strM, str8, str15);
                }
                pw7VarW.add(new pke(strM, pkeVar10.b, null));
            }
            gkeVar = (gke) ql2.M0(r29);
            if (gkeVar != null) {
                i23 = 0;
                pw7VarW.add(new pke(gkeVar.a, kcgVar.e(gz1.W, new String[0]), null));
            } else {
                i23 = 0;
            }
            if (pkeVar2 != null) {
                pw7VarW.add(new pke(pkeVar2.a, kcgVar.e(gz1.X, new String[i23]), null));
            }
            mx6 mx6VarH11113 = ayc.h0(bn1.n(pw7VarW));
            String strE1118 = kcgVar.e(gz1.Y, new String[i23]);
            if (qwiVarF2 != null) {
                strP = lra.p(qwiVarF2.a, str8, qwiVarF2.b);
            } else {
                strP = null;
            }
            if (strP == null) {
                str10 = str36;
            } else {
                str10 = strP;
            }
            String strE1119 = kcgVar.e(gz1.Z, new String[0]);
            if (oa8Var != null) {
                ea8 ea8VarA6 = oa8Var.a();
                String bestPattern18 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("yMMMd");
                bestPattern18.getClass();
                strY = r0.y(ea8VarA6, bestPattern18);
            } else {
                strY = null;
            }
            if (strY == null) {
                str11 = str36;
            } else {
                str11 = strY;
            }
            if (oa8Var != null) {
                LocalDateTime localDateTime6 = oa8Var.q;
                int hour6 = localDateTime6.getHour();
                int minute6 = localDateTime6.getMinute();
                SimpleDateFormat simpleDateFormat6 = new SimpleDateFormat(DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("jmm"), uLocale2);
                simpleDateFormat6.setTimeZone(TimeZone.GMT_ZONE);
                str12 = simpleDateFormat6.format(new Date(((((long) hour6) * 60) + ((long) minute6)) * 60000));
                str12.getClass();
            } else {
                str12 = null;
            }
            if (str12 == null) {
                str13 = str36;
            } else {
                str13 = str12;
            }
            if (qwiVarF2 != null) {
                strD = ry1.D("#" + (i21 / 60));
            } else {
                strD = null;
            }
            if (strD == null) {
                str14 = str36;
            } else {
                str14 = strD;
            }
            ?? r6 = r42;
            List<ske> listQ10 = ql2.q1(r6, i57);
            arrayList11 = new ArrayList(rl2.t0(listQ10, 10));
            while (r3.hasNext()) {
                arrayList11.add(new pke(skeVar.c, skeVar.a, null));
            }
            mx6 mx6VarH11114 = ayc.h0(arrayList11);
            size9 = list2.size() - ql2.q1(r6, i57).size();
            numValueOf4 = Integer.valueOf(size9);
            if (size9 > 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = null;
            }
            if (numValueOf4 != null) {
                int iIntValue114 = numValueOf4.intValue();
                strC4 = kcgVar.c(gz1.p0, iIntValue114, kcgVar.b(iIntValue114));
            } else {
                strC4 = null;
            }
            return new lke(bz1Var, nz1Var2, str7, z12, str38, tubVar, str39, str46, str24, str2, strA10, strE21, str3, str4, str5, mx6Var, strC114, mx6Var2, mx6Var3, str6, strE, hkeVar, ikeVar2, new oke(strD7, mx6VarH11113, strE1118, str10, strE1119, str11, str13, str14, mx6VarH11114, strC4), tkeVar, mx6VarH21, strA2, jkeVar, j2, z13, z14);
        }
        str7 = strQ;
        mx6Var = mx6VarH0;
        str8 = str;
        mx6Var2 = mx6VarH1;
        hkeVar = null;
        listQ2 = ql2.q1(rubVar.j, 7);
        if (listQ2.size() >= 4) {
            list = listQ2;
        } else {
            list = null;
        }
        if (list == null) {
            i6 = 7;
            uLocale2 = uLocale;
            mx6Var3 = mx6VarH2;
            ikeVar = null;
        } else {
            t47Var = (t47) bn1.E(list).iterator();
            if (!t47Var.u) {
                w46.b();
                return null;
            }
            iNextInt = t47Var.nextInt();
            if (t47Var.u) {
                i6 = 7;
            } else {
                i5 = ((c0d) list.get(iNextInt)).c;
                i6 = 7;
                while (true) {
                    iNextInt2 = t47Var.nextInt();
                    i7 = ((c0d) list.get(iNextInt2)).c;
                    if (i5 < i7) {
                        iNextInt = iNextInt2;
                    } else {
                        i7 = i5;
                    }
                    if (!t47Var.u) {
                        break;
                        break;
                    }
                    i5 = i7;
                    i6 = i6;
                    nz1Var = nz1Var;
                    i56 = i56;
                    mx6VarH2 = mx6VarH2;
                    gz1Var = gz1Var;
                    str6 = str6;
                    uLocale = uLocale;
                }
            }
            List listN9 = bn1.N(list.get(iNextInt));
            arrayList5 = new ArrayList();
            it = list.iterator();
            i8 = 0;
            while (it.hasNext()) {
                it2 = it;
                next = it2.next();
                i13 = i8 + 1;
                if (i8 < 0) {
                    bn1.b0();
                    throw null;
                }
                if (i8 != iNextInt) {
                    arrayList5.add(next);
                }
                it = it2;
                i8 = i13;
            }
            arrayListF1 = ql2.f1(listN9, arrayList5);
            String strE11110 = kcgVar.e(gz1.V, new String[0]);
            int size213 = arrayListF1.size();
            uLocale2 = uLocale;
            i9 = 0;
            i10 = 0;
            while (i9 < size) {
                Object obj111115 = arrayListF1.get(i9);
                i9++;
                i10 += ((c0d) obj111115).c;
            }
            String strB14 = kcgVar.b(size213);
            qwi qwiVarF19 = kcgVar.f(i10);
            String strC119 = kcgVar.c(gz1.o0, size213, strB14, lra.p(qwiVarF19.a, str8, qwiVarF19.b));
            arrayList6 = new ArrayList(rl2.t0(arrayListF1, 10));
            i11 = 0;
            while (i11 < size2) {
                Object obj111116 = arrayListF1.get(i11);
                i11++;
                arrayList6.add(((c0d) obj111116).a);
            }
            mx6 mx6VarH11115 = ayc.h0(arrayList6);
            mx6Var3 = mx6VarH2;
            arrayList7 = new ArrayList(rl2.t0(arrayListF1, 10));
            size3 = arrayListF1.size();
            i12 = 0;
            while (i12 < size3) {
                Object obj111117 = arrayListF1.get(i12);
                i12++;
                ArrayList arrayList314 = arrayListF1;
                str9 = ((c0d) obj111117).b;
                if (str9 == null) {
                    str9 = str36;
                }
                arrayList7.add(str9);
                arrayListF1 = arrayList314;
            }
            ikeVar = new ike(strE11110, strC119, mx6VarH11115, ayc.h0(arrayList7));
        }
        arrayList8 = rubVar.m;
        if (!z7) {
            arrayList8 = null;
            break;
        }
        arrayList8 = null;
        break;
        if (arrayList8 == null) {
            ikeVar2 = ikeVar;
            tkeVar = null;
        } else {
            size4 = arrayList8.size();
            i14 = 0;
            i15 = 0;
            while (i15 < size4) {
                Object obj111118 = arrayList8.get(i15);
                i15++;
                i14 += ((wu3) obj111118).d;
            }
            size5 = arrayList8.size();
            i16 = 0;
            i17 = 0;
            while (i17 < size5) {
                Object obj111119 = arrayList8.get(i17);
                i17++;
                i16 += ((wu3) obj111119).e;
                ikeVar = ikeVar;
            }
            ikeVar2 = ikeVar;
            String strE11111 = kcgVar.e(gz1.b0, new String[0]);
            ea8 ea8Var14 = ((wu3) ql2.K0(arrayList8)).a;
            ea8 ea8Var15 = ((wu3) ql2.S0(arrayList8)).a;
            i18 = i14;
            String bestPattern19 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
            bestPattern19.getClass();
            String strY14 = r0.y(ea8Var14, bestPattern19);
            String bestPattern110 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("MMMd");
            bestPattern110.getClass();
            String strE11112 = kcgVar.e(gz1.c0, strY14, r0.y(ea8Var15, bestPattern110));
            size6 = arrayList8.size();
            iB = 0;
            i19 = 0;
            while (i19 < size6) {
                Object obj1111110 = arrayList8.get(i19);
                i19++;
                iB += ((wu3) obj1111110).b();
            }
            String strE11113 = kcgVar.e(gz1.d0, kcgVar.b(iB / 60), kcgVar.b(iB % 60));
            int size214 = arrayList8.size();
            String strC1110 = kcgVar.c(gz1.q0, size214, kcgVar.b(size214));
            numValueOf2 = Integer.valueOf(i18);
            if (i18 <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                int iIntValue115 = numValueOf2.intValue();
                strC2 = kcgVar.c(gz1.r0, iIntValue115, kcgVar.b(iIntValue115));
            } else {
                strC2 = null;
            }
            numValueOf3 = Integer.valueOf(i16);
            if (i16 <= 0) {
                numValueOf3 = null;
            }
            if (numValueOf3 != null) {
                int iIntValue116 = numValueOf3.intValue();
                strC3 = kcgVar.c(gz1Var, iIntValue116, kcgVar.b(iIntValue116));
            } else {
                strC3 = null;
            }
            arrayList9 = new ArrayList(rl2.t0(arrayList8, 10));
            size7 = arrayList8.size();
            while (i20 < size7) {
                wu3 wu3Var7 = (wu3) arrayList8.get(i20);
                arrayList9.add(new uke(wu3Var7.b, wu3Var7.c, r0.y(wu3Var7.a, "EEEEE")));
                size7 = size7;
            }
            tkeVar = new tke(strE11111, strE11112, strE11113, strC1110, strC2, strC3, ayc.h0(arrayList9), ayc.h0(ql2.q1(rubVar.i, 3)));
        }
        es9Var = rubVar.n;
        if (es9Var == null) {
            i21 = i56;
            bz1Var = bz1Var2;
            nz1Var2 = nz1Var;
            jkeVar = null;
        } else {
            if (z7) {
                es9Var = null;
            } else {
                es9Var = null;
            }
            if (es9Var != null) {
                map = es9Var.c;
                ea8Var = es9Var.a;
                eu3.Companion.getClass();
                iA = ia8.a(ea8Var, tl8.I(ea8Var, 1, eu3.b));
                firstDayOfWeek = Calendar.getInstance((ULocale) r0.t).getFirstDayOfWeek();
                if (firstDayOfWeek == 1) {
                    i24 = i6;
                } else {
                    i24 = firstDayOfWeek - 1;
                }
                arrayList12 = new ArrayList(iA);
                i25 = 0;
                while (i25 < iA) {
                    eu3.Companion.getClass();
                    int i6113 = i24;
                    ea8VarI = tl8.I(ea8Var, i25, eu3.a);
                    int i6114 = i25 + 1;
                    nz1 nz1Var17 = nz1Var;
                    cs9Var = (cs9) map.get(Integer.valueOf(i6114));
                    Map map14 = map;
                    int i6115 = i56;
                    String strB15 = kcgVar.b(i6114);
                    if (cs9Var != null) {
                        str17 = cs9Var.a;
                        z3 = true;
                    } else {
                        z3 = false;
                        str17 = null;
                    }
                    bz1 bz1Var10 = bz1Var2;
                    if (ea8VarI.compareTo(es9Var.b) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    arrayList12.add(new kke(strB15, str17, z3, z4));
                    i24 = i6113;
                    map = map14;
                    nz1Var = nz1Var17;
                    i56 = i6115;
                    i25 = i6114;
                    bz1Var2 = bz1Var10;
                }
                Map map15 = map;
                nz1 nz1Var18 = nz1Var;
                i21 = i56;
                bz1Var = bz1Var2;
                int iC7 = ez1.C(ea8Var.b());
                eu3.Companion.getClass();
                ea8VarZ = tl8.z(ea8Var, ((iC7 - i24) + 7) % 7, eu3.a);
                it3 = map15.values().iterator();
                i26 = 0;
                while (it3.hasNext()) {
                    i26 += ((cs9) it3.next()).b;
                }
                qwi qwiVarF110 = kcgVar.f(i26);
                String strY15 = r0.y(ea8Var, "LLLL");
                String strValueOf7 = String.valueOf(ea8Var.q.getYear());
                String strA12 = kcgVar.a(bn1.O(kcgVar.e(gz1.e0, kcgVar.b(map15.size()), kcgVar.b(iA)), lra.p(qwiVarF110.a, str8, qwiVarF110.b)));
                i27 = i6;
                arrayList13 = new ArrayList(i27);
                while (i28 < i27) {
                    eu3.Companion.getClass();
                    arrayList13.add(ztkVar3.y(tl8.I(ea8VarZ, i28, eu3.a), "EEEEE"));
                }
                mx6 mx6VarH11116 = ayc.h0(arrayList13);
                int iA8 = ia8.a(ea8VarZ, ea8Var);
                mx6 mx6VarH11117 = ayc.h0(arrayList12);
                arrayList14 = new ArrayList();
                size10 = arrayList12.size();
                i29 = 0;
                while (i29 < size10) {
                    Object obj1111111 = arrayList12.get(i29);
                    i29++;
                    str16 = ((kke) obj1111111).c;
                    if (str16 != null) {
                        arrayList14.add(str16);
                    }
                }
                nz1Var2 = nz1Var18;
                jkeVar = new jke(strY15, strValueOf7, strA12, mx6VarH11116, iA8, mx6VarH11117, ayc.h0(ql2.y1(ql2.C1(arrayList14))));
            } else {
                i21 = i56;
                bz1Var = bz1Var2;
                nz1Var2 = nz1Var;
                jkeVar = null;
            }
        }
        String strD8 = kcgVar.d(kz1Var);
        pw7VarW = bn1.w();
        arrayList10 = new ArrayList();
        while (r3.hasNext()) {
            pkeVar3 = pkeVar;
            if (!e77.i((pke) obj19, pkeVar3)) {
                arrayList10.add(obj19);
            }
            pkeVar = pkeVar3;
        }
        pkeVar2 = pkeVar;
        size8 = arrayList10.size();
        i22 = 0;
        while (i22 < size8) {
            Object obj26 = arrayList10.get(i22);
            i22++;
            pke pkeVar11 = (pke) obj26;
            str15 = pkeVar11.c;
            strM = pkeVar11.a;
            if (str15 != null) {
                strM = cg5.m(strM, str8, str15);
            }
            pw7VarW.add(new pke(strM, pkeVar11.b, null));
        }
        gkeVar = (gke) ql2.M0(r29);
        if (gkeVar != null) {
            i23 = 0;
            pw7VarW.add(new pke(gkeVar.a, kcgVar.e(gz1.W, new String[0]), null));
        } else {
            i23 = 0;
        }
        if (pkeVar2 != null) {
            pw7VarW.add(new pke(pkeVar2.a, kcgVar.e(gz1.X, new String[i23]), null));
        }
        mx6 mx6VarH11118 = ayc.h0(bn1.n(pw7VarW));
        String strE11114 = kcgVar.e(gz1.Y, new String[i23]);
        if (qwiVarF2 != null) {
            strP = lra.p(qwiVarF2.a, str8, qwiVarF2.b);
        } else {
            strP = null;
        }
        if (strP == null) {
            str10 = str36;
        } else {
            str10 = strP;
        }
        String strE11115 = kcgVar.e(gz1.Z, new String[0]);
        if (oa8Var != null) {
            ea8 ea8VarA7 = oa8Var.a();
            String bestPattern111 = DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("yMMMd");
            bestPattern111.getClass();
            strY = r0.y(ea8VarA7, bestPattern111);
        } else {
            strY = null;
        }
        if (strY == null) {
            str11 = str36;
        } else {
            str11 = strY;
        }
        if (oa8Var != null) {
            LocalDateTime localDateTime7 = oa8Var.q;
            int hour7 = localDateTime7.getHour();
            int minute7 = localDateTime7.getMinute();
            SimpleDateFormat simpleDateFormat7 = new SimpleDateFormat(DateTimePatternGenerator.getInstance(uLocale2).getBestPattern("jmm"), uLocale2);
            simpleDateFormat7.setTimeZone(TimeZone.GMT_ZONE);
            str12 = simpleDateFormat7.format(new Date(((((long) hour7) * 60) + ((long) minute7)) * 60000));
            str12.getClass();
        } else {
            str12 = null;
        }
        if (str12 == null) {
            str13 = str36;
        } else {
            str13 = str12;
        }
        if (qwiVarF2 != null) {
            strD = ry1.D("#" + (i21 / 60));
        } else {
            strD = null;
        }
        if (strD == null) {
            str14 = str36;
        } else {
            str14 = strD;
        }
        ?? r7 = r42;
        List<ske> listQ11 = ql2.q1(r7, i57);
        arrayList11 = new ArrayList(rl2.t0(listQ11, 10));
        while (r3.hasNext()) {
            arrayList11.add(new pke(skeVar.c, skeVar.a, null));
        }
        mx6 mx6VarH11119 = ayc.h0(arrayList11);
        size9 = list2.size() - ql2.q1(r7, i57).size();
        numValueOf4 = Integer.valueOf(size9);
        if (size9 > 0) {
            numValueOf4 = null;
        } else {
            numValueOf4 = null;
        }
        if (numValueOf4 != null) {
            int iIntValue117 = numValueOf4.intValue();
            strC4 = kcgVar.c(gz1.p0, iIntValue117, kcgVar.b(iIntValue117));
        } else {
            strC4 = null;
        }
        return new lke(bz1Var, nz1Var2, str7, z12, str38, tubVar, str39, str46, str24, str2, strA10, strE21, str3, str4, str5, mx6Var, strC114, mx6Var2, mx6Var3, str6, strE, hkeVar, ikeVar2, new oke(strD8, mx6VarH11118, strE11114, str10, strE11115, str11, str13, str14, mx6VarH11119, strC4), tkeVar, mx6VarH21, strA2, jkeVar, j2, z13, z14);
    }

    public static w82 j(uu5 uu5Var) {
        cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
        w82 w82Var = cn2Var.f0;
        if (w82Var != null) {
            return w82Var;
        }
        int i = c92.a;
        w82 w82Var2 = new w82(dn2.d(cn2Var, 9), dn2.d(cn2Var, 25), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 34));
        cn2Var.f0 = w82Var2;
        return w82Var2;
    }

    public static s0h k(int i, uu5 uu5Var) {
        return t(((pl8) uu5Var.k(sl8.a)).a, uu5Var);
    }

    public static s0h l(long j, long j2, long j3, long j4, long j5, long j6, long j7, uu5 uu5Var, int i) {
        long jE = (i & 1) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j;
        long jE2 = (i & 2) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j2;
        ned nedVar = in2.u;
        return t(((pl8) uu5Var.k(sl8.a)).a, uu5Var).a(jE, jE2, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), (i & 16) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar) : j3, (i & 32) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar) : j4, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), null, (i & 2048) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar) : j5, (i & 4096) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar) : j6, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), (i & 16384) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar) : j7, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    public static jd9 n(zfh zfhVar) {
        v2 v2VarK0;
        v2 v2VarK1;
        List list;
        List list2;
        List list3;
        v2 v2Var = dvf.t;
        if (zfhVar == null || (list3 = zfhVar.a) == null) {
            v2VarK0 = v2Var;
        } else {
            List<weh> listN1 = ql2.n1(list3, new n75((byte) 26));
            ArrayList arrayList = new ArrayList(rl2.t0(listN1, 10));
            for (weh wehVar : listN1) {
                String strValueOf = String.valueOf(wehVar.a);
                String str = wehVar.b;
                String str2 = wehVar.c;
                String str3 = wehVar.e;
                arrayList.add(new if9(Integer.valueOf(wehVar.a), strValueOf, str, str2, str3 != null ? "https://image.tmdb.org/t/p/w185".concat(str3) : null, null));
            }
            v2VarK0 = ayc.k0(arrayList);
            if (v2VarK0 == null) {
                v2VarK0 = v2Var;
            }
        }
        int i = 0;
        if (zfhVar == null || (list2 = zfhVar.c) == null) {
            v2VarK1 = v2Var;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (ql2.E0(dh3.a, ((cgh) obj).c)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                arrayList3.add(A((cgh) obj2));
            }
            v2VarK1 = ayc.k0(arrayList3);
            if (v2VarK1 == null) {
                v2VarK1 = v2Var;
            }
        }
        if (zfhVar != null && (list = zfhVar.c) != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list) {
                if (ql2.E0(dh3.b, ((cgh) obj3).c)) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
            int size2 = arrayList4.size();
            while (i < size2) {
                Object obj4 = arrayList4.get(i);
                i++;
                arrayList5.add(A((cgh) obj4));
            }
            v2 v2VarK2 = ayc.k0(arrayList5);
            if (v2VarK2 != null) {
                v2Var = v2VarK2;
            }
        }
        return new jd9(v2VarK0, v2VarK1, v2Var);
    }

    public static ArrayList o(rub rubVar, bz1 bz1Var) {
        rubVar.getClass();
        dab dabVar = rubVar.o;
        ws4 ws4Var = tub.A;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            int iOrdinal = ((tub) next).ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        if (iOrdinal == 6) {
                            if (!dabVar.b) {
                                ArrayList arrayList = rubVar.m;
                                if (!arrayList.isEmpty()) {
                                    int size = arrayList.size();
                                    int i = 0;
                                    while (i < size) {
                                        Object obj = arrayList.get(i);
                                        i++;
                                        if (((wu3) obj).b() > 0) {
                                        }
                                    }
                                }
                            }
                        }
                        arrayListU.add(next);
                        break;
                    } else if (rubVar.j.size() >= 4) {
                        arrayListU.add(next);
                        break;
                        break;
                    }
                } else if (!dabVar.b && bz1Var != bz1.v) {
                    es9 es9Var = rubVar.n;
                    Map map = es9Var != null ? es9Var.c : null;
                    if (map == null) {
                        map = np4.q;
                    }
                    if (!map.isEmpty()) {
                        arrayListU.add(next);
                        break;
                        break;
                    }
                }
            } else if (!dabVar.b) {
                Collection collection = rubVar.k;
                if (collection == null) {
                    collection = mp4.q;
                }
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        if (((Number) it.next()).intValue() > 0) {
                            arrayListU.add(next);
                            break;
                            break;
                        }
                    }
                }
            }
        }
        return arrayListU;
    }

    public static nx4 p(int i, umh umhVar) {
        umhVar.getClass();
        int i2 = umhVar.e;
        String str = umhVar.b;
        String str2 = (str == null || xcg.X0(str)) ? null : str;
        ea8 ea8VarX = x(umhVar.g);
        String strH = umhVar.h();
        String strValueOf = String.valueOf(umhVar.a);
        Integer num = umhVar.h;
        String str3 = umhVar.c;
        String str4 = (str3 == null || xcg.X0(str3)) ? null : str3;
        Double d = umhVar.i;
        if (d == null || d.doubleValue() <= 0.0d) {
            d = null;
        }
        return new nx4(i2, i, ea8VarX, d, num, umhVar.j, str2, strH, strValueOf, str4);
    }

    public static s25 q(pw8 pw8Var) {
        List list;
        if (pw8Var != null && (list = pw8Var.h) != null) {
            Double dR = r(list, "imdb");
            Double dR2 = r(list, "metacritic");
            Integer numValueOf = dR2 != null ? Integer.valueOf(ul8.Q(dR2.doubleValue())) : null;
            Double dR3 = r(list, "tomatoes");
            Integer numValueOf2 = dR3 != null ? Integer.valueOf(ul8.Q(dR3.doubleValue())) : null;
            Double dR4 = r(list, "tmdb");
            Double dValueOf = dR4 != null ? Double.valueOf(dR4.doubleValue() / 10.0d) : null;
            Double dR5 = r(list, "letterboxd");
            Double dR6 = r(list, "trakt");
            Double dValueOf2 = dR6 != null ? Double.valueOf(dR6.doubleValue() / 10.0d) : null;
            Double dR7 = r(list, "popcorn", "tomatoesaudience");
            s25 s25Var = new s25(dR, numValueOf, numValueOf2, dValueOf, dR5, dValueOf2, dR7 != null ? Integer.valueOf(ul8.Q(dR7.doubleValue())) : null, r(list, "metacriticuser"), r(list, "rogerebert"), r(list, "myanimelist", "mal"), null, null, null, null, null, null, 64512);
            if (!s25Var.a()) {
                return s25Var;
            }
        }
        return null;
    }

    public static final Double r(List list, String... strArr) {
        Double d;
        Object next;
        Double d2;
        int length = strArr.length;
        int i = 0;
        while (true) {
            d = null;
            if (i >= length) {
                break;
            }
            String str = strArr[i];
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!edg.x0(((f39) next).a, str, true));
            f39 f39Var = (f39) next;
            if (f39Var != null && (d2 = f39Var.b) != null && d2.doubleValue() > 0.0d) {
                d = d2;
            }
            if (d != null) {
                break;
            }
            i++;
        }
        return d;
    }

    public static List s(String str, ijh ijhVar) {
        List listA = ijhVar != null ? ijhVar.a() : null;
        if (listA == null) {
            listA = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            String strA = ((ejh) it.next()).a("w780");
            if (strA != null) {
                arrayList.add(strA);
            }
        }
        return ql2.y1(ql2.C1(ql2.f1(bn1.P(str), arrayList)));
    }

    public static s0h t(cn2 cn2Var, uu5 uu5Var) {
        boolean z2;
        s0h s0hVarA = cn2Var.q0;
        if (s0hVarA == null) {
            uu5Var.i0(390452338);
            uu5Var.r(false);
            s0hVarA = null;
            z2 = false;
        } else {
            uu5Var.i0(-1788520081);
            j5h j5hVar = (j5h) uu5Var.k(k5h.a);
            if (e77.i(s0hVarA.k, j5hVar)) {
                z2 = false;
            } else {
                s0hVarA = s0hVarA.a(s0hVarA.a, s0hVarA.b, s0hVarA.c, s0hVarA.d, s0hVarA.e, s0hVarA.f, s0hVarA.g, s0hVarA.h, s0hVarA.i, s0hVarA.j, j5hVar, s0hVarA.l, s0hVarA.m, s0hVarA.n, s0hVarA.o, s0hVarA.p, s0hVarA.q, s0hVarA.r, s0hVarA.s, s0hVarA.t, s0hVarA.u, s0hVarA.v, s0hVarA.w, s0hVarA.x, s0hVarA.y, s0hVarA.z, s0hVarA.A, s0hVarA.B, s0hVarA.C, s0hVarA.D, s0hVarA.E, s0hVarA.F, s0hVarA.G, s0hVarA.H, s0hVarA.I, s0hVarA.J, s0hVarA.K, s0hVarA.L, s0hVarA.M, s0hVarA.N, s0hVarA.O, s0hVarA.P, s0hVarA.Q);
                cn2Var.q0 = s0hVarA;
                z2 = false;
            }
            uu5Var.r(z2);
        }
        if (s0hVarA == null) {
            uu5Var.i0(-1788321191);
            s0hVarA = new s0h(dn2.d(cn2Var, 17), dn2.d(cn2Var, 17), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 17), 0L, 0L, 0L, 0L, dn2.d(cn2Var, 25), dn2.d(cn2Var, 1), (j5h) uu5Var.k(k5h.a), dn2.d(cn2Var, 25), dn2.d(cn2Var, 23), wl2.c(0.12f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 1), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 1), dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 1), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), dn2.d(cn2Var, 1), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 18)), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 18)), dn2.d(cn2Var, 18));
            cn2Var.q0 = s0hVarA;
        } else {
            uu5Var.i0(-1788515437);
        }
        uu5Var.r(z2);
        return s0hVarA;
    }

    public static Double u(pw8 pw8Var) {
        Integer num;
        if (pw8Var != null) {
            num = pw8Var.c;
            if (num == null) {
                num = pw8Var.d;
            }
        } else {
            num = null;
        }
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                return Double.valueOf(((double) num.intValue()) / 10.0d);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0164  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [zi8] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    public static nv9 v(vjh vjhVar, pw8 pw8Var, String str) {
        Integer num;
        Object obj;
        Object obj2;
        Object obj3;
        ?? arrayList;
        Object obj4;
        ?? r0;
        zs8 zs8Var;
        vjhVar.getClass();
        str.getClass();
        s25 s25VarQ = q(pw8Var);
        int i = vjhVar.a;
        String strValueOf = String.valueOf(i);
        String str2 = vjhVar.c;
        Integer numI = vjhVar.i();
        String str3 = vjhVar.e;
        if (str3 == null || xcg.X0(str3)) {
            str3 = null;
        }
        String str4 = vjhVar.k;
        String strConcat = str4 != null ? "https://image.tmdb.org/t/p/w500".concat(str4) : null;
        if (strConcat == null) {
            strConcat = pw8Var != null ? pw8Var.l : null;
        }
        String str5 = vjhVar.l;
        String strConcat2 = str5 != null ? "https://image.tmdb.org/t/p/w780".concat(str5) : null;
        if (strConcat2 == null) {
            strConcat2 = pw8Var != null ? pw8Var.m : null;
        }
        List listS = s(strConcat2, vjhVar.q);
        Double dU = u(pw8Var);
        if (dU != null || ((dU = vjhVar.h) != null && dU.doubleValue() > 0.0d)) {
            num = null;
        } else {
            dU = null;
            num = null;
        }
        Integer num2 = vjhVar.i;
        Integer num3 = vjhVar.f;
        if (num3 == null) {
            num3 = pw8Var != null ? pw8Var.b : num;
        }
        String str6 = vjhVar.g;
        ?? r14 = str6;
        if (str6 == null) {
            r14 = pw8Var != null ? pw8Var.a : num;
        }
        ea8 ea8VarX = x(r14);
        Object obj5 = vjhVar.n;
        if (obj5 != null) {
            obj = num;
        } else if (pw8Var != null) {
            obj5 = pw8Var.i;
            obj = num;
        } else {
            obj5 = num;
            obj = obj5;
        }
        List listE = vjhVar.e();
        Object objA = vjhVar.a(str);
        if (objA == null) {
            objA = vjhVar.a("US");
        }
        if (objA != null) {
            obj2 = objA;
        } else if (pw8Var != null) {
            objA = pw8Var.j;
            obj2 = objA;
        } else {
            obj2 = obj;
        }
        Object obj6 = vjhVar.u;
        if (obj6 != null) {
            obj3 = obj6;
        } else if (pw8Var != null) {
            obj6 = pw8Var.k;
            obj3 = obj6;
        } else {
            obj3 = obj;
        }
        List list = vjhVar.x;
        if (list != null) {
            arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((pnh) it.next()).a);
            }
        } else {
            arrayList = obj;
        }
        String str7 = vjhVar.m;
        if (str7 != null) {
            boolean zX0 = xcg.X0(str7);
            obj4 = str7;
            if (zX0) {
                obj4 = obj;
            }
        } else {
            obj4 = obj;
        }
        String str8 = vjhVar.y;
        Object obj7 = (str8 == null || xcg.X0(str8)) ? obj : str8;
        Object obj8 = vjhVar.d;
        ?? r22 = arrayList;
        if (obj8 == null || obj8.equals(vjhVar.c)) {
            obj8 = obj;
        }
        ?? zi8Var = new zi8();
        ?? r23 = obj8;
        zi8Var.put(zs6.v, String.valueOf(i));
        ?? r1 = vjhVar.b;
        if (r1 == 0) {
            r1 = pw8Var != null ? pw8Var.e : obj;
            if (r1 == 0) {
                r1 = (pw8Var == null || (zs8Var = pw8Var.g) == null) ? obj : zs8Var.a;
            }
        }
        if (r1 != 0) {
            boolean zX1 = xcg.X0(r1);
            ?? r2 = r1;
            if (zX1) {
                r2 = obj;
            }
            if (r2 != 0) {
            }
        }
        if (pw8Var != null) {
            Integer num4 = pw8Var.f;
            r0 = num4;
            if (num4 == null) {
                zs8 zs8Var2 = pw8Var.g;
                if (zs8Var2 != null) {
                    r0 = zs8Var2.d;
                } else {
                    r0 = obj;
                }
            }
        } else {
            r0 = obj;
        }
        if (r0 != 0) {
            int iIntValue = r0.intValue();
            ?? r3 = r0;
            if (iIntValue <= 0) {
                r3 = obj;
            }
            if (r3 != 0) {
                zi8Var.put(zs6.t, String.valueOf(r3.intValue()));
            }
        }
        zi8 zi8VarB = zi8Var.b();
        if (s25VarQ != null) {
            obj = s25VarQ.a;
        }
        return new nv9(strValueOf, str2, numI, str3, strConcat, listS, dU, num2, num3, ea8VarX, obj5, listE, mp4.q, obj2, obj3, r22, obj4, obj7, null, r23, null, zi8VarB, obj, null, s25VarQ, null, null, null, 244318208);
    }

    public static ea8 x(String str) {
        Object acdVar;
        if (str == null) {
            return null;
        }
        if (xcg.X0(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            acdVar = ca8.b(ea8.Companion, xcg.t1(str, 'T'));
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (ea8) (acdVar instanceof acd ? null : acdVar);
    }

    public static ArrayList y(cnh cnhVar) {
        cnhVar.getClass();
        Iterable iterable = cnhVar.G;
        if (iterable == null) {
            iterable = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((lnh) obj).d != null) {
                arrayList.add(obj);
            }
        }
        List<lnh> listN1 = ql2.n1(arrayList, new n75((byte) 27));
        ArrayList arrayList2 = new ArrayList(rl2.t0(listN1, 10));
        for (lnh lnhVar : listN1) {
            Integer num = lnhVar.d;
            num.getClass();
            int iIntValue = num.intValue();
            Integer num2 = lnhVar.e;
            String str = lnhVar.g;
            String strConcat = str != null ? "https://image.tmdb.org/t/p/w500".concat(str) : null;
            String str2 = lnhVar.b;
            String str3 = (str2 == null || xcg.X0(str2)) ? null : str2;
            Integer num3 = lnhVar.e;
            ea8 ea8VarX = x(lnhVar.f);
            Integer num4 = lnhVar.a;
            String strValueOf = num4 != null ? String.valueOf(num4.intValue()) : null;
            Double d = lnhVar.h;
            Double d2 = (d == null || d.doubleValue() <= 0.0d) ? null : d;
            String str4 = lnhVar.c;
            arrayList2.add(new d0e(iIntValue, 1088, ea8VarX, d2, num2, num3, strConcat, str3, strValueOf, (str4 == null || xcg.X0(str4)) ? null : str4));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:174:0x026c  */
    public static cte z(cnh cnhVar, pw8 pw8Var, ore oreVar, Integer num, String str) {
        String str2;
        int iIntValue;
        String str3;
        List list;
        String str4;
        zs8 zs8Var;
        Integer num2;
        zs8 zs8Var2;
        Integer num3;
        bkh bkhVar;
        cnhVar.getClass();
        String str5 = cnhVar.m;
        str.getClass();
        s25 s25VarQ = q(pw8Var);
        ArrayList arrayListY = y(cnhVar);
        int i = cnhVar.a;
        String strValueOf = String.valueOf(i);
        String str6 = cnhVar.b;
        Integer numJ = cnhVar.j();
        String str7 = cnhVar.e;
        if (str7 == null || xcg.X0(str7)) {
            str7 = null;
        }
        String str8 = cnhVar.l;
        String strConcat = str8 != null ? "https://image.tmdb.org/t/p/w500".concat(str8) : null;
        if (strConcat == null) {
            strConcat = pw8Var != null ? pw8Var.l : null;
        }
        String strConcat2 = str5 != null ? "https://image.tmdb.org/t/p/w780".concat(str5) : null;
        if (strConcat2 == null) {
            strConcat2 = pw8Var != null ? pw8Var.m : null;
        }
        String strConcat3 = str5 != null ? "https://image.tmdb.org/t/p/w780".concat(str5) : null;
        if (strConcat3 == null) {
            strConcat3 = pw8Var != null ? pw8Var.m : null;
        }
        List listS = s(strConcat3, cnhVar.v);
        Double dU = u(pw8Var);
        if (dU == null && ((dU = cnhVar.i) == null || dU.doubleValue() <= 0.0d)) {
            dU = null;
        }
        Integer num4 = cnhVar.j;
        List list2 = cnhVar.f;
        Integer num5 = list2 != null ? (Integer) ql2.M0(list2) : null;
        if (num5 == null) {
            num5 = num;
        }
        String str9 = cnhVar.g;
        if (str9 == null) {
            str9 = pw8Var != null ? pw8Var.a : null;
        }
        ea8 ea8VarX = x(str9);
        String str10 = cnhVar.o;
        if (str10 != null) {
            str2 = str10;
        } else if (pw8Var != null) {
            str10 = pw8Var.i;
            str2 = str10;
        } else {
            str2 = null;
        }
        List list3 = cnhVar.p;
        String str11 = (list3 == null || (bkhVar = (bkh) ql2.M0(list3)) == null) ? null : bkhVar.b;
        List listE = cnhVar.e();
        String str12 = str11;
        Integer num6 = cnhVar.q;
        if (num6 != null) {
            iIntValue = num6.intValue();
        } else if (arrayListY.isEmpty()) {
            iIntValue = 0;
        } else {
            int size = arrayListY.size();
            int i2 = 0;
            int i3 = 0;
            while (i2 < size) {
                Object obj = arrayListY.get(i2);
                i2++;
                int i4 = size;
                if (((d0e) obj).a > 0 && (i3 = i3 + 1) < 0) {
                    bn1.a0();
                    throw null;
                }
                size = i4;
            }
            iIntValue = i3;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer num7 = cnhVar.r;
        ArrayList arrayList = new ArrayList();
        int size2 = arrayListY.size();
        int i5 = 0;
        while (i5 < size2) {
            int i6 = size2;
            Object obj2 = arrayListY.get(i5);
            i5++;
            ArrayList arrayList2 = arrayListY;
            if (((d0e) obj2).a > 0) {
                arrayList.add(obj2);
            }
            size2 = i6;
            arrayListY = arrayList2;
        }
        ArrayList arrayList3 = arrayListY;
        int size3 = arrayList.size();
        int iIntValue2 = 0;
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = arrayList.get(i7);
            i7++;
            ArrayList arrayList4 = arrayList;
            Integer num8 = ((d0e) obj3).b;
            iIntValue2 += num8 != null ? num8.intValue() : 0;
            arrayList = arrayList4;
        }
        Integer numValueOf2 = Integer.valueOf(iIntValue2);
        if (iIntValue2 <= 0) {
            numValueOf2 = null;
        }
        String strA = cnhVar.a(str);
        if (strA == null) {
            strA = cnhVar.a("US");
        }
        if (strA == null) {
            strA = pw8Var != null ? pw8Var.j : null;
        }
        String str13 = cnhVar.z;
        if (str13 != null) {
            str3 = str13;
        } else if (pw8Var != null) {
            str13 = pw8Var.k;
            str3 = str13;
        } else {
            str3 = null;
        }
        List list4 = cnhVar.d;
        if (list4 == null) {
            List list5 = cnhVar.C;
            if (list5 != null) {
                ArrayList arrayList5 = new ArrayList(rl2.t0(list5, 10));
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    arrayList5.add(((pnh) it.next()).a);
                }
                list = arrayList5;
            } else {
                list = null;
            }
        } else {
            list = list4;
        }
        String str14 = cnhVar.n;
        String str15 = (str14 == null || xcg.X0(str14)) ? null : str14;
        String str16 = cnhVar.D;
        String str17 = (str16 == null || xcg.X0(str16)) ? null : str16;
        String str18 = cnhVar.c;
        String str19 = (str18 == null || str18.equals(cnhVar.b)) ? null : str18;
        zi8 zi8Var = new zi8();
        zi8Var.put(zs6.v, String.valueOf(i));
        fnh fnhVar = cnhVar.H;
        if (fnhVar == null || (str4 = fnhVar.a) == null) {
            str4 = pw8Var != null ? pw8Var.e : null;
            if (str4 == null) {
                str4 = (pw8Var == null || (zs8Var = pw8Var.g) == null) ? null : zs8Var.a;
            }
        }
        if (str4 != null) {
            if (xcg.X0(str4)) {
                str4 = null;
            }
            if (str4 != null) {
            }
        }
        if (fnhVar == null || (num2 = fnhVar.b) == null) {
            num2 = (pw8Var == null || (zs8Var2 = pw8Var.g) == null) ? null : zs8Var2.c;
        }
        if (num2 != null) {
            if (num2.intValue() <= 0) {
                num2 = null;
            }
            if (num2 != null) {
            }
        }
        if (pw8Var == null) {
            num3 = null;
        } else {
            num3 = pw8Var.f;
            if (num3 == null) {
                zs8 zs8Var3 = pw8Var.g;
                if (zs8Var3 != null) {
                    num3 = zs8Var3.d;
                } else {
                    num3 = null;
                }
            }
        }
        if (num3 != null) {
            if (num3.intValue() <= 0) {
                num3 = null;
            }
            if (num3 != null) {
                zi8Var.put(zs6.t, String.valueOf(num3.intValue()));
            }
        }
        return new cte(strValueOf, str6, numJ, str7, strConcat, strConcat2, listS, dU, num4, num5, ea8VarX, str2, str12, null, listE, mp4.q, false, null, numValueOf, num7, numValueOf2, arrayList3, strA, str3, list, str15, str17, null, str19, oreVar, zi8Var.b(), s25VarQ != null ? s25VarQ.a : null, null, s25VarQ, null, null, null, 139264, 29);
    }

    @Override // defpackage.kn1
    public final Rect a(Activity activity) throws Exception {
        DisplayCutout displayCutoutI;
        byte b = this.q;
        jn1 jn1Var = kn1.b;
        switch (b) {
            case 6:
                Rect rect = new Rect();
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                defaultDisplay.getRectSize(rect);
                if (!activity.isInMultiWindowMode()) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Resources resources = activity.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    int i = rect.bottom + dimensionPixelSize;
                    if (i == point.y) {
                        rect.bottom = i;
                    } else {
                        int i2 = rect.right + dimensionPixelSize;
                        if (i2 == point.x) {
                            rect.right = i2;
                        }
                    }
                }
                return rect;
            case 7:
                Rect rect2 = new Rect();
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    if (activity.isInMultiWindowMode()) {
                        Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                        objInvoke.getClass();
                        rect2.set((Rect) objInvoke);
                    } else {
                        Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                        objInvoke2.getClass();
                        rect2.set((Rect) objInvoke2);
                    }
                    break;
                } catch (Exception e) {
                    if (!(e instanceof NoSuchFieldException) && !(e instanceof NoSuchMethodException) && !(e instanceof IllegalAccessException) && !(e instanceof InvocationTargetException)) {
                        throw e;
                    }
                    jn1Var.getClass();
                    Log.w(jn1.b, e);
                    activity.getWindowManager().getDefaultDisplay().getRectSize(rect2);
                }
                Display defaultDisplay2 = activity.getWindowManager().getDefaultDisplay();
                Point point2 = new Point();
                defaultDisplay2.getRealSize(point2);
                if (!activity.isInMultiWindowMode()) {
                    Resources resources2 = activity.getResources();
                    int identifier2 = resources2.getIdentifier("navigation_bar_height", "dimen", "android");
                    int dimensionPixelSize2 = identifier2 > 0 ? resources2.getDimensionPixelSize(identifier2) : 0;
                    int i3 = rect2.bottom + dimensionPixelSize2;
                    if (i3 == point2.y) {
                        rect2.bottom = i3;
                    } else {
                        int i4 = rect2.right + dimensionPixelSize2;
                        if (i4 == point2.x) {
                            rect2.right = i4;
                        } else if (rect2.left == dimensionPixelSize2) {
                            rect2.left = 0;
                        }
                    }
                }
                if ((rect2.width() < point2.x || rect2.height() < point2.y) && !activity.isInMultiWindowMode() && (displayCutoutI = l50.i(defaultDisplay2)) != null) {
                    if (rect2.left == l50.v(displayCutoutI)) {
                        rect2.left = 0;
                    }
                    if (point2.x - rect2.right == l50.w(displayCutoutI)) {
                        rect2.right = l50.w(displayCutoutI) + rect2.right;
                    }
                    if (rect2.top == l50.x(displayCutoutI)) {
                        rect2.top = 0;
                    }
                    if (point2.y - rect2.bottom == l50.u(displayCutoutI)) {
                        rect2.bottom = l50.u(displayCutoutI) + rect2.bottom;
                    }
                }
                return rect2;
            default:
                Configuration configuration2 = activity.getResources().getConfiguration();
                try {
                    Field declaredField2 = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(configuration2);
                    Object objInvoke3 = obj2.getClass().getDeclaredMethod("getBounds", null).invoke(obj2, null);
                    objInvoke3.getClass();
                    return new Rect((Rect) objInvoke3);
                } catch (Exception e2) {
                    if (!(e2 instanceof NoSuchFieldException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException)) {
                        throw e2;
                    }
                    jn1Var.getClass();
                    Log.w(jn1.b, e2);
                    return A.a(activity);
                }
        }
    }

    @Override // defpackage.x0h
    public final void b(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-2101003086);
        int i2 = (uu5Var.g(this) ? 32 : 16) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            cz2Var.p(uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6((Object) this, (Object) cz2Var, i, (byte) 9);
        }
    }

    @Override // defpackage.q86
    public final e96 c() {
        return new sk1();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.sg7
    public final Object d(j56 j56Var, ja3 ja3Var) {
        tg7 tg7Var;
        ImageReader imageReader;
        switch (this.q) {
            case 19:
                long j = j56Var.u;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (j >> 32), (int) (j & 4294967295L), Bitmap.Config.ARGB_8888);
                j56Var.c(gs.b(new Canvas(bitmapCreateBitmap)), null);
                return bitmapCreateBitmap;
            default:
                if (ja3Var instanceof tg7) {
                    tg7Var = (tg7) ja3Var;
                    int i = tg7Var.y;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        tg7Var.y = i - Integer.MIN_VALUE;
                    } else {
                        tg7Var = new tg7(this, (la3) ja3Var);
                    }
                } else {
                    tg7Var = new tg7(this, (la3) ja3Var);
                }
                Object objT = tg7Var.w;
                int i2 = tg7Var.y;
                if (i2 == 0) {
                    d26.N(objT);
                    long j2 = j56Var.u;
                    Looper looperMyLooper = Looper.myLooper();
                    if (looperMyLooper == null) {
                        looperMyLooper = Looper.getMainLooper();
                    }
                    ImageReader imageReaderNewInstance = ImageReader.newInstance((int) (j2 >> 32), (int) (j2 & 4294967295L), 1, 1);
                    try {
                        tg7Var.v = imageReaderNewInstance;
                        tg7Var.y = 1;
                        fy1 fy1Var = new fy1(1, ayc.J(tg7Var));
                        fy1Var.w();
                        imageReaderNewInstance.setOnImageAvailableListener(new ug7(fy1Var), bn1.v(looperMyLooper));
                        Surface surface = imageReaderNewInstance.getSurface();
                        Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                        try {
                            canvasLockHardwareCanvas.drawColor(rn3.Y(-72057594037927936L), PorterDuff.Mode.CLEAR);
                            j56Var.c(gs.b(canvasLockHardwareCanvas), null);
                            surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                            objT = fy1Var.t();
                            jc3 jc3Var = jc3.q;
                            if (objT == jc3Var) {
                                return jc3Var;
                            }
                            imageReader = imageReaderNewInstance;
                        } catch (Throwable th) {
                            surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        imageReader = imageReaderNewInstance;
                        throw th;
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    imageReader = tg7Var.v;
                    try {
                        d26.N(objT);
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            bv3.l(imageReader, th);
                            throw th4;
                        }
                    }
                }
                Bitmap bitmapL0 = xg7.L0((Image) objT);
                bv3.l(imageReader, null);
                return bitmapL0;
        }
    }

    @Override // defpackage.x04
    public final float e(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    @Override // defpackage.kka
    public final String f() {
        return "expected an Int value";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016f  */
    /* JADX WARN: Code duplicated, block: B:101:0x0172  */
    /* JADX WARN: Code duplicated, block: B:103:0x0182  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:112:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:114:0x0205  */
    /* JADX WARN: Code duplicated, block: B:117:0x0212  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0118  */
    /* JADX WARN: Code duplicated, block: B:86:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x011e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0123  */
    /* JADX WARN: Code duplicated, block: B:90:0x0126  */
    /* JADX WARN: Code duplicated, block: B:93:0x012f  */
    /* JADX WARN: Code duplicated, block: B:95:0x014c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0167  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void g(final boolean z2, final boolean z3, final u57 u57Var, sr9 sr9Var, final s0h s0hVar, final fje fjeVar, float f, float f2, uu5 uu5Var, final int i, final int i2) {
        sr9 sr9Var2;
        int i3;
        int i4;
        int i5;
        float f3;
        boolean z4;
        final sr9 sr9Var3;
        final float f4;
        final float f5;
        uu5 uu5Var2;
        f0d f0dVarW;
        sr9 sr9Var4;
        float f6;
        int i6;
        float f7;
        float f8;
        boolean zBooleanValue;
        long j;
        float f9;
        id5 id5VarI0;
        ?? r0;
        float f10;
        d5g d5gVarN;
        id5 id5VarI1;
        d5g d5gVarN2;
        uu5 uu5Var3;
        long j2;
        float f11;
        int i7;
        uu5 uu5Var4 = uu5Var;
        uu5Var4.k0(1035477640);
        int i8 = (uu5Var4.h(z2) ? 4 : 2) | i | (uu5Var4.h(z3) ? 32 : 16) | (uu5Var4.g(u57Var) ? 256 : 128);
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                sr9Var2 = sr9Var;
                i8 |= uu5Var4.g(sr9Var2) ? 2048 : 1024;
            }
            if (uu5Var4.g(s0hVar)) {
                i3 = 16384;
            } else {
                i3 = 8192;
            }
            int i10 = i8 | i3;
            if (uu5Var4.g(fjeVar)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i5 = i10 | i4;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    f3 = f;
                    int i11 = uu5Var4.d(f3) ? 1048576 : 524288;
                    i5 |= i11;
                } else {
                    f3 = f;
                }
                i5 |= i11;
            } else {
                f3 = f;
            }
            if ((12582912 & i) == 0) {
                if ((i2 & 128) == 0 || !uu5Var4.d(f2)) {
                    i7 = 4194304;
                } else {
                    i7 = 8388608;
                }
                i5 |= i7;
            }
            if ((38347923 & i5) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var4.Y(i5 & 1, z4)) {
                uu5Var4.d0();
                if ((i & 1) != 0 || uu5Var4.D()) {
                    if (i9 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i2 & 64) != 0) {
                        i5 &= -3670017;
                        f6 = 2.0f;
                    } else {
                        f6 = f3;
                    }
                    if ((i2 & 128) != 0) {
                        f7 = 1.0f;
                        sr9 sr9Var5 = sr9Var4;
                        i6 = i5 & (-29360129);
                        sr9Var3 = sr9Var5;
                    } else {
                        sr9 sr9Var6 = sr9Var4;
                        i6 = i5;
                        sr9Var3 = sr9Var6;
                        f7 = f2;
                    }
                    f8 = f6;
                } else {
                    uu5Var4.b0();
                    if ((i2 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        i5 &= -29360129;
                    }
                    i6 = i5;
                    sr9Var3 = sr9Var2;
                    f8 = f3;
                    f7 = f2;
                }
                uu5Var4.s();
                zBooleanValue = ((Boolean) zr4.z(u57Var, uu5Var4, (i6 >> 6) & 14).getValue()).booleanValue();
                if (!z2) {
                    j = s0hVar.n;
                } else if (z3) {
                    j = s0hVar.o;
                } else if (zBooleanValue) {
                    j = s0hVar.l;
                } else {
                    j = s0hVar.m;
                }
                f9 = f7;
                id5VarI0 = jn4.i0(4, uu5Var4);
                if (z2) {
                    uu5Var4.i0(-1674528831);
                    f10 = f9;
                    r0 = 0;
                    d5gVarN = lsf.a(j, id5VarI0, null, uu5Var4, 0, 12);
                    uu5Var4.r(false);
                } else {
                    r0 = 0;
                    f10 = f9;
                    uu5Var4.i0(-1674448076);
                    d5gVarN = tl8.N(new wl2(j), uu5Var4);
                    uu5Var4.r(false);
                }
                d5g d5gVar = d5gVarN;
                id5VarI1 = jn4.i0(1, uu5Var4);
                if (z2) {
                    uu5Var4.i0(-1674266664);
                    if (zBooleanValue) {
                        f11 = f8;
                    } else {
                        f11 = f10;
                    }
                    d5gVarN2 = b00.a(f11, id5VarI1, null, uu5Var, 0, 12);
                    uu5 uu5Var5 = uu5Var;
                    uu5Var5.r(r0);
                    uu5Var3 = uu5Var5;
                } else {
                    uu5Var4.i0(-1674084601);
                    d5gVarN2 = tl8.N(new cf4(f10), uu5Var4);
                    uu5Var4.r(r0);
                    uu5Var3 = uu5Var4;
                }
                e4a e4aVarN = tl8.N(h8e.c(((cf4) d5gVarN2.getValue()).q, ((wl2) d5gVar.getValue()).a), uu5Var3);
                if (!z2) {
                    j2 = s0hVar.g;
                } else if (z3) {
                    j2 = s0hVar.h;
                } else if (zBooleanValue) {
                    j2 = s0hVar.e;
                } else {
                    j2 = s0hVar.f;
                }
                zz zzVarA = lsf.a(j2, jn4.i0(4, uu5Var3), null, uu5Var3, 0, 12);
                ll1 ll1Var = (ll1) e4aVarN.getValue();
                tn1.a(r0, uu5Var3, bv3.s(ual.e(sr9Var3, ll1Var.b(), ll1Var.a(), fjeVar), new hyd((Object) fjeVar, (Object) new i1h(new on7(zzVarA, d5g.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3)), (byte) 24)));
                f5 = f10;
                f4 = f8;
                uu5Var2 = uu5Var3;
            } else {
                uu5Var4.b0();
                sr9Var3 = sr9Var2;
                f4 = f3;
                f5 = f2;
                uu5Var2 = uu5Var4;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: wua
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.q.g(z2, z3, u57Var, sr9Var3, s0hVar, fjeVar, f4, f5, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i8 |= 3072;
        sr9Var2 = sr9Var;
        if (uu5Var4.g(s0hVar)) {
            i3 = 16384;
        } else {
            i3 = 8192;
        }
        int i12 = i8 | i3;
        if (uu5Var4.g(fjeVar)) {
            i4 = 131072;
        } else {
            i4 = 65536;
        }
        i5 = i12 | i4;
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f3 = f;
                if (uu5Var4.d(f3)) {
                }
                i5 |= i11;
            } else {
                f3 = f;
            }
            i5 |= i11;
        } else {
            f3 = f;
        }
        if ((12582912 & i) == 0) {
            if ((i2 & 128) == 0) {
                i7 = 4194304;
            } else {
                i7 = 4194304;
            }
            i5 |= i7;
        }
        if ((38347923 & i5) != 38347922) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var4.Y(i5 & 1, z4)) {
            uu5Var4.d0();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i2 & 64) != 0) {
                    i5 &= -3670017;
                    f6 = 2.0f;
                } else {
                    f6 = f3;
                }
                if ((i2 & 128) != 0) {
                    f7 = 1.0f;
                    sr9 sr9Var7 = sr9Var4;
                    i6 = i5 & (-29360129);
                    sr9Var3 = sr9Var7;
                } else {
                    sr9 sr9Var8 = sr9Var4;
                    i6 = i5;
                    sr9Var3 = sr9Var8;
                    f7 = f2;
                }
                f8 = f6;
            } else {
                if (i9 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i2 & 64) != 0) {
                    i5 &= -3670017;
                    f6 = 2.0f;
                } else {
                    f6 = f3;
                }
                if ((i2 & 128) != 0) {
                    f7 = 1.0f;
                    sr9 sr9Var9 = sr9Var4;
                    i6 = i5 & (-29360129);
                    sr9Var3 = sr9Var9;
                } else {
                    sr9 sr9Var10 = sr9Var4;
                    i6 = i5;
                    sr9Var3 = sr9Var10;
                    f7 = f2;
                }
                f8 = f6;
            }
            uu5Var4.s();
            zBooleanValue = ((Boolean) zr4.z(u57Var, uu5Var4, (i6 >> 6) & 14).getValue()).booleanValue();
            if (!z2) {
                j = s0hVar.n;
            } else if (z3) {
                j = s0hVar.o;
            } else if (zBooleanValue) {
                j = s0hVar.l;
            } else {
                j = s0hVar.m;
            }
            f9 = f7;
            id5VarI0 = jn4.i0(4, uu5Var4);
            if (z2) {
                uu5Var4.i0(-1674528831);
                f10 = f9;
                r0 = 0;
                d5gVarN = lsf.a(j, id5VarI0, null, uu5Var4, 0, 12);
                uu5Var4.r(false);
            } else {
                r0 = 0;
                f10 = f9;
                uu5Var4.i0(-1674448076);
                d5gVarN = tl8.N(new wl2(j), uu5Var4);
                uu5Var4.r(false);
            }
            d5g d5gVar2 = d5gVarN;
            id5VarI1 = jn4.i0(1, uu5Var4);
            if (z2) {
                uu5Var4.i0(-1674266664);
                if (zBooleanValue) {
                    f11 = f8;
                } else {
                    f11 = f10;
                }
                d5gVarN2 = b00.a(f11, id5VarI1, null, uu5Var, 0, 12);
                uu5 uu5Var6 = uu5Var;
                uu5Var6.r(r0);
                uu5Var3 = uu5Var6;
            } else {
                uu5Var4.i0(-1674084601);
                d5gVarN2 = tl8.N(new cf4(f10), uu5Var4);
                uu5Var4.r(r0);
                uu5Var3 = uu5Var4;
            }
            e4a e4aVarN2 = tl8.N(h8e.c(((cf4) d5gVarN2.getValue()).q, ((wl2) d5gVar2.getValue()).a), uu5Var3);
            if (!z2) {
                j2 = s0hVar.g;
            } else if (z3) {
                j2 = s0hVar.h;
            } else if (zBooleanValue) {
                j2 = s0hVar.e;
            } else {
                j2 = s0hVar.f;
            }
            zz zzVarA2 = lsf.a(j2, jn4.i0(4, uu5Var3), null, uu5Var3, 0, 12);
            ll1 ll1Var2 = (ll1) e4aVarN2.getValue();
            tn1.a(r0, uu5Var3, bv3.s(ual.e(sr9Var3, ll1Var2.b(), ll1Var2.a(), fjeVar), new hyd((Object) fjeVar, (Object) new i1h(new on7(zzVarA2, d5g.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 3)), (byte) 24)));
            f5 = f10;
            f4 = f8;
            uu5Var2 = uu5Var3;
        } else {
            uu5Var4.b0();
            sr9Var3 = sr9Var2;
            f4 = f3;
            f5 = f2;
            uu5Var2 = uu5Var4;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: wua
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.q.g(z2, z3, u57Var, sr9Var3, s0hVar, fjeVar, f4, f5, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public final void h(String str, ut5 ut5Var, boolean z2, boolean z3, vbd vbdVar, u57 u57Var, boolean z4, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, s0h s0hVar, s1b s1bVar, cz2 cz2Var5, uu5 uu5Var, int i) {
        int i2;
        boolean z5;
        boolean z6;
        vbd vbdVar2;
        s1b s1bVar2;
        int i3;
        s1b s1bVar3;
        cz2 cz2VarN;
        uu5Var.k0(-1732281618);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(ut5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            z5 = z2;
            i2 |= uu5Var.h(z5) ? 256 : 128;
        } else {
            z5 = z2;
        }
        if ((i & 3072) == 0) {
            z6 = z3;
            i2 |= uu5Var.h(z6) ? 2048 : 1024;
        } else {
            z6 = z3;
        }
        if ((i & 24576) == 0) {
            vbdVar2 = vbdVar;
            i2 |= uu5Var.g(vbdVar2) ? 16384 : 8192;
        } else {
            vbdVar2 = vbdVar;
        }
        if ((i & 196608) == 0) {
            i2 |= uu5Var.g(u57Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= uu5Var.h(z4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= uu5Var.i(cz2Var2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= uu5Var.i(null) ? 536870912 : 268435456;
        }
        int i4 = 2048;
        int i5 = 14155776 | (uu5Var.i(cz2Var3) ? 4 : 2) | (uu5Var.i(cz2Var4) ? 32 : 16) | (uu5Var.i(null) ? 256 : 128);
        if (!uu5Var.i(null)) {
            i4 = 1024;
        }
        int i6 = i5 | i4 | (uu5Var.g(s0hVar) ? 16384 : 8192) | 65536;
        int i7 = i2;
        if (uu5Var.Y(i7 & 1, ((i2 & 306783379) == 306783378 && (i6 & 4793491) == 4793490) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                i3 = i6 & (-458753);
                s1bVar3 = new s1b(16.0f, 16.0f, 16.0f, 16.0f);
            } else {
                uu5Var.b0();
                i3 = i6 & (-458753);
                s1bVar3 = s1bVar;
            }
            uu5Var.s();
            boolean z7 = ((i7 & 14) == 4) | ((i7 & 57344) == 16384);
            Object objT = uu5Var.T();
            if (z7 || objT == a13.a) {
                b40 b40Var = new b40(str);
                vbdVar2.getClass();
                objT = new agi(b40Var, zma.a);
                uu5Var.t0(objT);
            }
            String str2 = ((agi) objT).a.t;
            byte b = 0;
            z1h z1hVar = new z1h(0);
            if (cz2Var == null) {
                uu5Var.i0(1927010204);
                uu5Var.r(false);
                cz2VarN = null;
            } else {
                uu5Var.i0(1927010205);
                cz2VarN = ul8.N(-1819131923, new xua(cz2Var, b), uu5Var);
                uu5Var.r(false);
            }
            int i8 = i7 >> 12;
            int i9 = i3 << 18;
            h7e.a(str2, ut5Var, z1hVar, cz2VarN, cz2Var2, cz2Var3, cz2Var4, null, z6, z5, z4, u57Var, s1bVar3, s0hVar, cz2Var5, uu5Var, (i7 & 112) | (i8 & 57344) | (i8 & 458752) | (i9 & 3670016) | (i9 & 29360128) | (i9 & 234881024) | (i9 & 1879048192), ((i7 >> 9) & 14) | ((i7 >> 3) & 112) | (i8 & 896) | ((i7 >> 6) & 7168) | ((i3 << 3) & 458752) | 1572864);
            s1bVar2 = s1bVar3;
        } else {
            uu5Var.b0();
            s1bVar2 = s1bVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ow4(this, str, ut5Var, z2, z3, vbdVar2, u57Var, z4, cz2Var, cz2Var2, cz2Var3, cz2Var4, s0hVar, s1bVar2, cz2Var5, i);
        }
    }

    public final rj8 m(sj8 sj8Var, rj8 rj8Var, rj8 rj8Var2) {
        switch (this.q) {
            case 21:
                xj8 xj8Var = (xj8) rj8Var;
                xj8 xj8Var2 = (xj8) rj8Var2;
                Object obj = xj8Var.a;
                int i = xj8Var.b;
                return xj8Var2 == null ? new xj8(i, obj) : new wj8(obj, i, xj8Var2);
            default:
                ck8 ck8Var = (ck8) sj8Var;
                bk8 bk8Var = (bk8) rj8Var;
                bk8 bk8Var2 = (bk8) rj8Var2;
                T t2 = bk8Var.get();
                if (t2 == 0) {
                    return null;
                }
                int i2 = bk8Var.a;
                return bk8Var2 == null ? new bk8(ck8Var.y, t2, i2) : new ak8(ck8Var.y, t2, i2, bk8Var2);
        }
    }

    public final rj8 w(sj8 sj8Var, Object obj, int i, rj8 rj8Var) {
        switch (this.q) {
            case 21:
                xj8 xj8Var = (xj8) rj8Var;
                return xj8Var == null ? new xj8(i, obj) : new wj8(obj, i, xj8Var);
            default:
                ck8 ck8Var = (ck8) sj8Var;
                bk8 bk8Var = (bk8) rj8Var;
                return bk8Var == null ? new bk8(ck8Var.y, obj, i) : new ak8(ck8Var.y, obj, i, bk8Var);
        }
    }
}
