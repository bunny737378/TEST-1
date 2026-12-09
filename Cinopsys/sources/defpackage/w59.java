package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class w59 {
    public static final Set m = ze0.f1(new String[]{null, "standard"});
    public final t69 a;
    public final zmh b;
    public final ydi c;
    public final ha7 d;
    public final tz8 e;
    public final yy0 f;
    public final ate g;
    public final rud h;
    public final wu4 i;
    public final w1j j;
    public final ef8 k;
    public final i23 l;

    public w59(t69 t69Var, zmh zmhVar, ydi ydiVar, ha7 ha7Var, tz8 tz8Var, yy0 yy0Var, ate ateVar, rud rudVar, wu4 wu4Var, w1j w1jVar) {
        t69Var.getClass();
        zmhVar.getClass();
        ydiVar.getClass();
        ha7Var.getClass();
        tz8Var.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        w1jVar.getClass();
        this.a = t69Var;
        this.b = zmhVar;
        this.c = ydiVar;
        this.d = ha7Var;
        this.e = tz8Var;
        this.f = yy0Var;
        this.g = ateVar;
        this.h = rudVar;
        this.i = wu4Var;
        this.j = w1jVar;
        this.k = new ef8("MdblistStructureBackfiller");
        this.l = new i23();
    }

    public static List i(g79 g79Var, LinkedHashMap linkedHashMap) {
        List<c79> listB = g79Var.b();
        mp4 mp4Var = mp4.q;
        if (listB == null) {
            listB = mp4Var;
        }
        ArrayList arrayList = new ArrayList();
        for (c79 c79Var : listB) {
            Integer numC = c79Var.c();
            Integer num = null;
            if (numC != null) {
                List list = (List) linkedHashMap.get(numC);
                if (list == null) {
                    list = mp4Var;
                }
                int size = list.size();
                Integer numB = c79Var.b();
                int iIntValue = numB != null ? numB.intValue() : 0;
                if (size >= iIntValue && iIntValue != 0) {
                    numC = null;
                }
                num = numC;
            }
            if (num != null) {
                arrayList.add(num);
            }
        }
        return ql2.y1(ql2.C1(arrayList));
    }

    public static ArrayList j(p8i p8iVar) {
        List list;
        String str;
        List listC = p8iVar.c();
        if (listC == null) {
            listC = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((zwh) obj).b > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            zwh zwhVar = (zwh) obj2;
            int i2 = zwhVar.b;
            Integer num = zwhVar.f.d;
            String str2 = zwhVar.d;
            String str3 = zwhVar.l;
            Integer num2 = zwhVar.h;
            Double d = zwhVar.i;
            String str4 = zwhVar.n;
            bzh bzhVar = zwhVar.r;
            arrayList2.add(new k59(i2, num, str2, str3, num2, d, str4, (bzhVar == null || (list = bzhVar.g) == null || (str = (String) ql2.M0(list)) == null) ? null : "https://".concat(str)));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:113:0x0301 A[Catch: Exception -> 0x030d, CancellationException -> 0x031e, TRY_LEAVE, TryCatch #0 {Exception -> 0x030d, blocks: (B:111:0x02fd, B:113:0x0301), top: B:157:0x02fd }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0227 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x025d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0198 A[Catch: Exception -> 0x0388, CancellationException -> 0x03af, TryCatch #8 {CancellationException -> 0x03af, blocks: (B:138:0x0353, B:59:0x0192, B:61:0x0198, B:64:0x01e2, B:65:0x01ed, B:67:0x01f3, B:69:0x0209, B:70:0x0211, B:72:0x021d, B:137:0x0344, B:141:0x037c, B:142:0x037d, B:29:0x00ab, B:33:0x00c0, B:55:0x0146, B:57:0x0154, B:58:0x017c, B:36:0x00cb, B:41:0x00f5, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x011a, B:49:0x0126, B:51:0x0135, B:52:0x0139, B:39:0x00d2), top: B:160:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f3 A[Catch: Exception -> 0x0388, CancellationException -> 0x03af, TryCatch #8 {CancellationException -> 0x03af, blocks: (B:138:0x0353, B:59:0x0192, B:61:0x0198, B:64:0x01e2, B:65:0x01ed, B:67:0x01f3, B:69:0x0209, B:70:0x0211, B:72:0x021d, B:137:0x0344, B:141:0x037c, B:142:0x037d, B:29:0x00ab, B:33:0x00c0, B:55:0x0146, B:57:0x0154, B:58:0x017c, B:36:0x00cb, B:41:0x00f5, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x011a, B:49:0x0126, B:51:0x0135, B:52:0x0139, B:39:0x00d2), top: B:160:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0209 A[Catch: Exception -> 0x0388, CancellationException -> 0x03af, TryCatch #8 {CancellationException -> 0x03af, blocks: (B:138:0x0353, B:59:0x0192, B:61:0x0198, B:64:0x01e2, B:65:0x01ed, B:67:0x01f3, B:69:0x0209, B:70:0x0211, B:72:0x021d, B:137:0x0344, B:141:0x037c, B:142:0x037d, B:29:0x00ab, B:33:0x00c0, B:55:0x0146, B:57:0x0154, B:58:0x017c, B:36:0x00cb, B:41:0x00f5, B:42:0x0104, B:44:0x010a, B:46:0x0116, B:47:0x011a, B:49:0x0126, B:51:0x0135, B:52:0x0139, B:39:0x00d2), top: B:160:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0235 A[Catch: Exception -> 0x033d, CancellationException -> 0x0379, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0379, blocks: (B:16:0x0047, B:73:0x0221, B:75:0x0227, B:102:0x02ba, B:78:0x0235, B:80:0x023b, B:81:0x023d, B:82:0x0246, B:84:0x024c, B:86:0x025a, B:91:0x026c, B:93:0x0277, B:94:0x0279, B:96:0x029a, B:100:0x02ae, B:23:0x007d), top: B:160:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x023b A[Catch: Exception -> 0x0260, CancellationException -> 0x0379, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0379, blocks: (B:16:0x0047, B:73:0x0221, B:75:0x0227, B:102:0x02ba, B:78:0x0235, B:80:0x023b, B:81:0x023d, B:82:0x0246, B:84:0x024c, B:86:0x025a, B:91:0x026c, B:93:0x0277, B:94:0x0279, B:96:0x029a, B:100:0x02ae, B:23:0x007d), top: B:160:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:84:0x024c A[Catch: Exception -> 0x0260, CancellationException -> 0x0379, TRY_ENTER, TryCatch #2 {CancellationException -> 0x0379, blocks: (B:16:0x0047, B:73:0x0221, B:75:0x0227, B:102:0x02ba, B:78:0x0235, B:80:0x023b, B:81:0x023d, B:82:0x0246, B:84:0x024c, B:86:0x025a, B:91:0x026c, B:93:0x0277, B:94:0x0279, B:96:0x029a, B:100:0x02ae, B:23:0x007d), top: B:160:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:86:0x025a A[Catch: Exception -> 0x0260, CancellationException -> 0x0379, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0379, blocks: (B:16:0x0047, B:73:0x0221, B:75:0x0227, B:102:0x02ba, B:78:0x0235, B:80:0x023b, B:81:0x023d, B:82:0x0246, B:84:0x024c, B:86:0x025a, B:91:0x026c, B:93:0x0277, B:94:0x0279, B:96:0x029a, B:100:0x02ae, B:23:0x007d), top: B:160:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02a3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.util.LinkedHashMap, java.util.Set] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x02fa -> B:157:0x02fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:137:0x0344 -> B:181:0x0353). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(java.util.Collection r24, defpackage.ut5 r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w59.a(java.util.Collection, ut5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa A[Catch: Exception -> 0x01d1, CancellationException -> 0x01db, TryCatch #2 {CancellationException -> 0x01db, Exception -> 0x01d1, blocks: (B:15:0x0033, B:88:0x01c8, B:20:0x0044, B:85:0x01a6, B:23:0x0052, B:44:0x00c2, B:45:0x00cd, B:47:0x00d3, B:49:0x00e7, B:50:0x00ef, B:51:0x00f5, B:55:0x00fe, B:56:0x0107, B:58:0x010d, B:60:0x0119, B:63:0x012b, B:65:0x0135, B:67:0x013b, B:72:0x0147, B:73:0x014b, B:76:0x015e, B:77:0x0167, B:79:0x016d, B:81:0x0179, B:82:0x017d, B:26:0x005e, B:38:0x0093, B:41:0x00aa, B:29:0x0065, B:31:0x006b, B:36:0x0076), top: B:99:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3 A[Catch: Exception -> 0x01d1, CancellationException -> 0x01db, TryCatch #2 {CancellationException -> 0x01db, Exception -> 0x01d1, blocks: (B:15:0x0033, B:88:0x01c8, B:20:0x0044, B:85:0x01a6, B:23:0x0052, B:44:0x00c2, B:45:0x00cd, B:47:0x00d3, B:49:0x00e7, B:50:0x00ef, B:51:0x00f5, B:55:0x00fe, B:56:0x0107, B:58:0x010d, B:60:0x0119, B:63:0x012b, B:65:0x0135, B:67:0x013b, B:72:0x0147, B:73:0x014b, B:76:0x015e, B:77:0x0167, B:79:0x016d, B:81:0x0179, B:82:0x017d, B:26:0x005e, B:38:0x0093, B:41:0x00aa, B:29:0x0065, B:31:0x006b, B:36:0x0076), top: B:99:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7 A[Catch: Exception -> 0x01d1, CancellationException -> 0x01db, TryCatch #2 {CancellationException -> 0x01db, Exception -> 0x01d1, blocks: (B:15:0x0033, B:88:0x01c8, B:20:0x0044, B:85:0x01a6, B:23:0x0052, B:44:0x00c2, B:45:0x00cd, B:47:0x00d3, B:49:0x00e7, B:50:0x00ef, B:51:0x00f5, B:55:0x00fe, B:56:0x0107, B:58:0x010d, B:60:0x0119, B:63:0x012b, B:65:0x0135, B:67:0x013b, B:72:0x0147, B:73:0x014b, B:76:0x015e, B:77:0x0167, B:79:0x016d, B:81:0x0179, B:82:0x017d, B:26:0x005e, B:38:0x0093, B:41:0x00aa, B:29:0x0065, B:31:0x006b, B:36:0x0076), top: B:99:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:58:0x010d A[Catch: Exception -> 0x01d1, CancellationException -> 0x01db, TryCatch #2 {CancellationException -> 0x01db, Exception -> 0x01d1, blocks: (B:15:0x0033, B:88:0x01c8, B:20:0x0044, B:85:0x01a6, B:23:0x0052, B:44:0x00c2, B:45:0x00cd, B:47:0x00d3, B:49:0x00e7, B:50:0x00ef, B:51:0x00f5, B:55:0x00fe, B:56:0x0107, B:58:0x010d, B:60:0x0119, B:63:0x012b, B:65:0x0135, B:67:0x013b, B:72:0x0147, B:73:0x014b, B:76:0x015e, B:77:0x0167, B:79:0x016d, B:81:0x0179, B:82:0x017d, B:26:0x005e, B:38:0x0093, B:41:0x00aa, B:29:0x0065, B:31:0x006b, B:36:0x0076), top: B:99:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0119 A[Catch: Exception -> 0x01d1, CancellationException -> 0x01db, TryCatch #2 {CancellationException -> 0x01db, Exception -> 0x01d1, blocks: (B:15:0x0033, B:88:0x01c8, B:20:0x0044, B:85:0x01a6, B:23:0x0052, B:44:0x00c2, B:45:0x00cd, B:47:0x00d3, B:49:0x00e7, B:50:0x00ef, B:51:0x00f5, B:55:0x00fe, B:56:0x0107, B:58:0x010d, B:60:0x0119, B:63:0x012b, B:65:0x0135, B:67:0x013b, B:72:0x0147, B:73:0x014b, B:76:0x015e, B:77:0x0167, B:79:0x016d, B:81:0x0179, B:82:0x017d, B:26:0x005e, B:38:0x0093, B:41:0x00aa, B:29:0x0065, B:31:0x006b, B:36:0x0076), top: B:99:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x012a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0135 A[Catch: Exception -> 0x01d1, CancellationException -> 0x01db, TryCatch #2 {CancellationException -> 0x01db, Exception -> 0x01d1, blocks: (B:15:0x0033, B:88:0x01c8, B:20:0x0044, B:85:0x01a6, B:23:0x0052, B:44:0x00c2, B:45:0x00cd, B:47:0x00d3, B:49:0x00e7, B:50:0x00ef, B:51:0x00f5, B:55:0x00fe, B:56:0x0107, B:58:0x010d, B:60:0x0119, B:63:0x012b, B:65:0x0135, B:67:0x013b, B:72:0x0147, B:73:0x014b, B:76:0x015e, B:77:0x0167, B:79:0x016d, B:81:0x0179, B:82:0x017d, B:26:0x005e, B:38:0x0093, B:41:0x00aa, B:29:0x0065, B:31:0x006b, B:36:0x0076), top: B:99:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0142 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0144  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:79:0x016d A[Catch: Exception -> 0x01d1, CancellationException -> 0x01db, TryCatch #2 {CancellationException -> 0x01db, Exception -> 0x01d1, blocks: (B:15:0x0033, B:88:0x01c8, B:20:0x0044, B:85:0x01a6, B:23:0x0052, B:44:0x00c2, B:45:0x00cd, B:47:0x00d3, B:49:0x00e7, B:50:0x00ef, B:51:0x00f5, B:55:0x00fe, B:56:0x0107, B:58:0x010d, B:60:0x0119, B:63:0x012b, B:65:0x0135, B:67:0x013b, B:72:0x0147, B:73:0x014b, B:76:0x015e, B:77:0x0167, B:79:0x016d, B:81:0x0179, B:82:0x017d, B:26:0x005e, B:38:0x0093, B:41:0x00aa, B:29:0x0065, B:31:0x006b, B:36:0x0076), top: B:99:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ce  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
    
        if (r1 != r12) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c5, code lost:
    
        if (r1 == r12) goto L87;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w59.b(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0096 A[PHI: r9 r11 r12
      0x0096: PHI (r9v2 int) = (r9v0 int), (r9v1 int), (r9v3 int) binds: [B:19:0x005d, B:23:0x0071, B:27:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r11v2 java.util.List) = (r11v0 java.util.List), (r11v1 java.util.List), (r11v4 java.util.List) binds: [B:19:0x005d, B:23:0x0071, B:27:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x0096: PHI (r12v2 gt5) = (r12v0 gt5), (r12v1 gt5), (r12v3 gt5) binds: [B:19:0x005d, B:23:0x0071, B:27:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
    
        if (r13 != r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d9, code lost:
    
        if (r13 == r6) goto L38;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d9 -> B:39:0x00dc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r8, int r9, java.util.List r10, java.util.List r11, defpackage.gt5 r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w59.c(java.lang.String, int, java.util.List, java.util.List, gt5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable d(int i, int i2, la3 la3Var) {
        p59 p59Var;
        if (la3Var instanceof p59) {
            p59Var = (p59) la3Var;
            int i3 = p59Var.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                p59Var.x = i3 - Integer.MIN_VALUE;
            } else {
                p59Var = new p59(this, la3Var);
            }
        } else {
            p59Var = new p59(this, la3Var);
        }
        Object objI = p59Var.v;
        int i4 = p59Var.x;
        if (i4 == 0) {
            d26.N(objI);
            p59Var.x = 1;
            objI = this.b.i(i, i2, p59Var, null);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objI);
        }
        pbd pbdVar = (pbd) objI;
        if (!pbdVar.a()) {
            return null;
        }
        rmh rmhVar = (rmh) pbdVar.d;
        List listA = rmhVar != null ? rmhVar.a() : null;
        if (listA == null) {
            listA = mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((umh) obj).b() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList.get(i5);
            i5++;
            umh umhVar = (umh) obj2;
            int iB = umhVar.b();
            int iD = umhVar.d();
            String strE = umhVar.e();
            String strA = umhVar.a();
            Integer numG = umhVar.g();
            Double dJ = umhVar.j();
            String strC = umhVar.c();
            rx4.t.getClass();
            arrayList2.add(new k59(iB, new Integer(iD), strE, strA, numG, dJ, er4.p(strC), umhVar.h(), true));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(int i, la3 la3Var, List list) {
        q59 q59Var;
        if (la3Var instanceof q59) {
            q59Var = (q59) la3Var;
            int i2 = q59Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q59Var.y = i2 - Integer.MIN_VALUE;
            } else {
                q59Var = new q59(this, la3Var);
            }
        } else {
            q59Var = new q59(this, la3Var);
        }
        q59 q59Var2 = q59Var;
        Object objE = q59Var2.w;
        int i3 = q59Var2.y;
        try {
            if (i3 == 0) {
                d26.N(objE);
                ydi ydiVar = this.c;
                String strValueOf = String.valueOf(i);
                q59Var2.v = list;
                q59Var2.y = 1;
                bm2 bm2Var = ydiVar.a;
                objE = bm2Var.e(qo6.b, "shows/{id}/seasons", new rdi(strValueOf, "full,episodes,images", (byte) 3), new wdi(bm2Var, (byte) 9), q59Var2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                list = q59Var2.v;
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (pbdVar.a()) {
                Set setD1 = ql2.D1(list);
                Iterable iterable = (List) pbdVar.d;
                if (iterable == null) {
                    iterable = mp4.q;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (setD1.contains(new Integer(((p8i) obj).g()))) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    p8i p8iVar = (p8i) obj2;
                    ArrayList arrayListJ = j(p8iVar);
                    if (arrayListJ.isEmpty()) {
                        arrayListJ = null;
                    }
                    k3b k3bVar = arrayListJ != null ? new k3b(new Integer(p8iVar.g()), arrayListJ) : null;
                    if (k3bVar != null) {
                        arrayList2.add(k3bVar);
                    }
                }
                Map mapB0 = jk8.b0(arrayList2);
                if (!mapB0.isEmpty()) {
                    return mapB0;
                }
            }
            return null;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public final sm8 f(j59 j59Var, int i) {
        int size = j59Var.c().size() - i;
        if (i > 0) {
            leg.X0(this.k.a, null, i + " of " + j59Var.c().size() + " shows did not get a season tree", false);
        }
        return (size != 0 || (i <= 0 && j59Var.a() <= 0)) ? new rm8(size) : new qm8("no show could be given a season tree");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, la3 la3Var) {
        r59 r59Var;
        if (la3Var instanceof r59) {
            r59Var = (r59) la3Var;
            int i = r59Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                r59Var.y = i - Integer.MIN_VALUE;
            } else {
                r59Var = new r59(this, la3Var);
            }
        } else {
            r59Var = new r59(this, la3Var);
        }
        Object objB = r59Var.w;
        int i2 = r59Var.y;
        i23 i23Var = this.l;
        if (i2 == 0) {
            d26.N(objB);
            Long l = (Long) i23Var.c(str);
            if (l != null) {
                gu3 gu3Var = gu3.a;
                if (gu3.A() - l.longValue() < 300000) {
                    return Boolean.TRUE;
                }
            }
            r59Var.v = str;
            r59Var.y = 1;
            objB = b(str, r59Var);
            Object obj = jc3.q;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = r59Var.v;
            d26.N(objB);
        }
        if (!((Boolean) objB).booleanValue()) {
            return Boolean.FALSE;
        }
        gu3 gu3Var2 = gu3.a;
        i23Var.g(str, new Long(gu3.A()));
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[Catch: Exception -> 0x013f, CancellationException -> 0x0160, TryCatch #2 {CancellationException -> 0x0160, Exception -> 0x013f, blocks: (B:12:0x002d, B:30:0x00a0, B:32:0x00a8, B:34:0x00ae, B:35:0x00b0, B:37:0x00ba, B:38:0x00c0, B:39:0x00c9, B:41:0x00cf, B:43:0x00db, B:45:0x00e1, B:48:0x00f3, B:49:0x00f7, B:50:0x00ff, B:26:0x0084, B:52:0x0105, B:54:0x011c, B:55:0x0125, B:56:0x013e), top: B:63:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae A[Catch: Exception -> 0x013f, CancellationException -> 0x0160, TryCatch #2 {CancellationException -> 0x0160, Exception -> 0x013f, blocks: (B:12:0x002d, B:30:0x00a0, B:32:0x00a8, B:34:0x00ae, B:35:0x00b0, B:37:0x00ba, B:38:0x00c0, B:39:0x00c9, B:41:0x00cf, B:43:0x00db, B:45:0x00e1, B:48:0x00f3, B:49:0x00f7, B:50:0x00ff, B:26:0x0084, B:52:0x0105, B:54:0x011c, B:55:0x0125, B:56:0x013e), top: B:63:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[Catch: Exception -> 0x013f, CancellationException -> 0x0160, TryCatch #2 {CancellationException -> 0x0160, Exception -> 0x013f, blocks: (B:12:0x002d, B:30:0x00a0, B:32:0x00a8, B:34:0x00ae, B:35:0x00b0, B:37:0x00ba, B:38:0x00c0, B:39:0x00c9, B:41:0x00cf, B:43:0x00db, B:45:0x00e1, B:48:0x00f3, B:49:0x00f7, B:50:0x00ff, B:26:0x0084, B:52:0x0105, B:54:0x011c, B:55:0x0125, B:56:0x013e), top: B:63:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf A[Catch: Exception -> 0x013f, CancellationException -> 0x0160, TryCatch #2 {CancellationException -> 0x0160, Exception -> 0x013f, blocks: (B:12:0x002d, B:30:0x00a0, B:32:0x00a8, B:34:0x00ae, B:35:0x00b0, B:37:0x00ba, B:38:0x00c0, B:39:0x00c9, B:41:0x00cf, B:43:0x00db, B:45:0x00e1, B:48:0x00f3, B:49:0x00f7, B:50:0x00ff, B:26:0x0084, B:52:0x0105, B:54:0x011c, B:55:0x0125, B:56:0x013e), top: B:63:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00db A[Catch: Exception -> 0x013f, CancellationException -> 0x0160, TryCatch #2 {CancellationException -> 0x0160, Exception -> 0x013f, blocks: (B:12:0x002d, B:30:0x00a0, B:32:0x00a8, B:34:0x00ae, B:35:0x00b0, B:37:0x00ba, B:38:0x00c0, B:39:0x00c9, B:41:0x00cf, B:43:0x00db, B:45:0x00e1, B:48:0x00f3, B:49:0x00f7, B:50:0x00ff, B:26:0x0084, B:52:0x0105, B:54:0x011c, B:55:0x0125, B:56:0x013e), top: B:63:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105 A[Catch: Exception -> 0x013f, CancellationException -> 0x0160, TryCatch #2 {CancellationException -> 0x0160, Exception -> 0x013f, blocks: (B:12:0x002d, B:30:0x00a0, B:32:0x00a8, B:34:0x00ae, B:35:0x00b0, B:37:0x00ba, B:38:0x00c0, B:39:0x00c9, B:41:0x00cf, B:43:0x00db, B:45:0x00e1, B:48:0x00f3, B:49:0x00f7, B:50:0x00ff, B:26:0x0084, B:52:0x0105, B:54:0x011c, B:55:0x0125, B:56:0x013e), top: B:63:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0125 A[Catch: Exception -> 0x013f, CancellationException -> 0x0160, TryCatch #2 {CancellationException -> 0x0160, Exception -> 0x013f, blocks: (B:12:0x002d, B:30:0x00a0, B:32:0x00a8, B:34:0x00ae, B:35:0x00b0, B:37:0x00ba, B:38:0x00c0, B:39:0x00c9, B:41:0x00cf, B:43:0x00db, B:45:0x00e1, B:48:0x00f3, B:49:0x00f7, B:50:0x00ff, B:26:0x0084, B:52:0x0105, B:54:0x011c, B:55:0x0125, B:56:0x013e), top: B:63:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009d -> B:30:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.util.List r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w59.h(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        t59 t59Var;
        Object acdVar;
        String strD;
        if (la3Var instanceof t59) {
            t59Var = (t59) la3Var;
            int i = t59Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                t59Var.x = i - Integer.MIN_VALUE;
            } else {
                t59Var = new t59(this, la3Var);
            }
        } else {
            t59Var = new t59(this, la3Var);
        }
        Object objO = t59Var.v;
        int i2 = t59Var.x;
        if (i2 == 0) {
            d26.N(objO);
            List listN = bn1.N(str);
            t59Var.x = 1;
            objO = this.g.o(listN, t59Var);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        yre yreVar = (yre) ql2.M0((List) objO);
        String strB = yreVar != null ? yreVar.b() : null;
        if (strB == null || xcg.X0(strB)) {
            return null;
        }
        try {
            wa7 wa7Var = (wa7) xa7.g(this.d.d(strB)).get("trakt");
            acdVar = (wa7Var == null || (strD = xa7.h(wa7Var).d()) == null) ? null : edg.G0(10, strD);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (acdVar instanceof acd) {
            acdVar = null;
        }
        Integer num = (Integer) acdVar;
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        return num;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f7 A[RETURN] */
    public final Object l(String str, int i, List list, List list2, la3 la3Var) {
        u59 u59Var;
        List list3;
        int i2;
        String str2;
        List<k59> list4;
        int i3;
        List list5;
        String str3;
        String strB;
        Integer num;
        if (la3Var instanceof u59) {
            u59Var = (u59) la3Var;
            int i4 = u59Var.B;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                u59Var.B = i4 - Integer.MIN_VALUE;
            } else {
                u59Var = new u59(this, la3Var);
            }
        } else {
            u59Var = new u59(this, la3Var);
        }
        Object obj = u59Var.z;
        int i5 = u59Var.B;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        wu4 wu4Var = this.i;
        tv4 tv4Var = null;
        if (i5 == 0) {
            d26.N(obj);
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k59 k59Var = (k59) it.next();
                arrayList.add(new lv4(str, i, k59Var.a(), null, k59Var.i(), null, k59Var.d(), k59Var.h(), false, null, null, null, null, k59Var.f(), k59Var.e(), 0, k59Var.b(), null, k59Var.g(), 3489361));
            }
            u59Var.v = str;
            u59Var.w = list;
            list3 = list2;
            u59Var.x = list3;
            u59Var.y = i;
            u59Var.B = 1;
            if (wu4Var.p(arrayList, u59Var) != jc3Var) {
                i2 = i;
                str2 = str;
                list4 = list;
            }
            return jc3Var;
        }
        if (i5 == 1) {
            int i6 = u59Var.y;
            list3 = u59Var.x;
            list4 = u59Var.w;
            str2 = u59Var.v;
            d26.N(obj);
            i2 = i6;
        } else if (i5 == 2) {
            i3 = u59Var.y;
            list5 = u59Var.w;
            str3 = u59Var.v;
            d26.N(obj);
            list4 = list5;
            str2 = str3;
            num = new Integer(list4.size());
            u59Var.v = null;
            u59Var.w = null;
            u59Var.x = null;
            u59Var.y = i3;
            u59Var.B = 3;
            if (this.h.q(i3, u59Var, num, str2) == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i5 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woiVar;
        int iQ = kk8.Q(rl2.t0(list3, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj2 : list3) {
            linkedHashMap.put(new Integer(((lv4) obj2).d), obj2);
        }
        ArrayList arrayList2 = new ArrayList();
        for (k59 k59Var2 : list4) {
            lv4 lv4Var = (lv4) cg5.i(k59Var2.a(), linkedHashMap);
            if (lv4Var != null) {
                String str4 = lv4Var.r;
                long j = lv4Var.a;
                int iA = k59Var2.a();
                String str5 = lv4Var.e;
                Integer numI = k59Var2.i();
                Integer num2 = numI == null ? lv4Var.f : numI;
                String str6 = lv4Var.g;
                String strD = k59Var2.d();
                String str7 = strD == null ? lv4Var.h : strD;
                String strH = k59Var2.h();
                if (strH == null) {
                    strH = lv4Var.i;
                }
                String str8 = strH;
                Integer numF = k59Var2.f();
                if (numF == null) {
                    numF = lv4Var.o;
                }
                Integer num3 = numF;
                Double dE = k59Var2.e();
                if (dE == null) {
                    dE = lv4Var.p;
                }
                Double d = dE;
                String str9 = ((!k59Var2.c() || m.contains(str4)) && (strB = k59Var2.b()) != null) ? strB : str4;
                String strG = k59Var2.g();
                if (strG == null) {
                    strG = lv4Var.t;
                }
                tv4Var = new tv4(j, i2, iA, str5, num2, str6, str7, str8, num3, d, str9, strG);
            }
            int i7 = i2;
            if (tv4Var != null) {
                arrayList2.add(tv4Var);
            }
            i2 = i7;
            tv4Var = null;
            linkedHashMap = linkedHashMap;
        }
        int i8 = i2;
        if (arrayList2.isEmpty()) {
            i3 = i8;
            num = new Integer(list4.size());
            u59Var.v = null;
            u59Var.w = null;
            u59Var.x = null;
            u59Var.y = i3;
            u59Var.B = 3;
            if (this.h.q(i3, u59Var, num, str2) == jc3Var) {
                return woiVar;
            }
        } else {
            u59Var.v = str2;
            u59Var.w = list4;
            u59Var.x = null;
            u59Var.y = i8;
            u59Var.B = 2;
            Object objM0 = leg.M0(u59Var, new iu4(wu4Var, arrayList2, null, (byte) 1), wu4Var.a, false, true);
            if (objM0 != jc3Var) {
                objM0 = woiVar;
            }
            if (objM0 != jc3Var) {
                i3 = i8;
                list5 = list4;
                str3 = str2;
                list4 = list5;
                str2 = str3;
                num = new Integer(list4.size());
                u59Var.v = null;
                u59Var.w = null;
                u59Var.x = null;
                u59Var.y = i3;
                u59Var.B = 3;
                if (this.h.q(i3, u59Var, num, str2) == jc3Var) {
                    return woiVar;
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0150  */
    /* JADX WARN: Code duplicated, block: B:66:0x0181  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01a5 -> B:72:0x01a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(java.lang.String r33, defpackage.g79 r34, defpackage.la3 r35) {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w59.m(java.lang.String, g79, la3):java.lang.Object");
    }
}
