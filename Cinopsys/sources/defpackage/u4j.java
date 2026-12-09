package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class u4j extends ojg implements gt5 {
    public Object A;
    public String B;
    public Object C;
    public Iterator D;
    public Object E;
    public boolean F;
    public boolean G;
    public int H;
    public byte I;
    public final /* synthetic */ w6j J;
    public final /* synthetic */ String K;
    public final /* synthetic */ Integer L;
    public final /* synthetic */ String M;
    public final /* synthetic */ Integer N;
    public final /* synthetic */ Boolean O;
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ List R;
    public final /* synthetic */ ArrayList S;
    public final /* synthetic */ String T;
    public final /* synthetic */ LinkedHashMap U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public Map w;
    public w6j x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4j(w6j w6jVar, String str, Integer num, String str2, Integer num2, Boolean bool, int i, List list, List list2, ArrayList arrayList, String str3, LinkedHashMap linkedHashMap, boolean z, boolean z2, ja3 ja3Var) {
        super(1, ja3Var);
        this.J = w6jVar;
        this.K = str;
        this.L = num;
        this.M = str2;
        this.N = num2;
        this.O = bool;
        this.P = i;
        this.Q = list;
        this.R = list2;
        this.S = arrayList;
        this.T = str3;
        this.U = linkedHashMap;
        this.V = z;
        this.W = z2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((u4j) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new u4j(this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0454  */
    /* JADX WARN: Code duplicated, block: B:104:0x046b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0477  */
    /* JADX WARN: Code duplicated, block: B:107:0x047e  */
    /* JADX WARN: Code duplicated, block: B:111:0x04e7 A[PHI: r3 r9 r12 r16 r18 r28 r29
      0x04e7: PHI (r3v21 u4j) = (r3v15 u4j), (r3v15 u4j), (r3v0 u4j) binds: [B:100:0x0452, B:110:0x04e5, B:12:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x04e7: PHI (r9v30 w6j) = (r9v27 w6j), (r9v27 w6j), (r9v31 w6j) binds: [B:100:0x0452, B:110:0x04e5, B:12:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x04e7: PHI (r12v23 jc3) = (r12v19 jc3), (r12v19 jc3), (r12v24 jc3) binds: [B:100:0x0452, B:110:0x04e5, B:12:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x04e7: PHI (r16v28 java.lang.String) = (r16v24 java.lang.String), (r16v24 java.lang.String), (r16v29 java.lang.String) binds: [B:100:0x0452, B:110:0x04e5, B:12:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x04e7: PHI (r18v24 java.util.ArrayList) = (r18v20 java.util.ArrayList), (r18v20 java.util.ArrayList), (r18v25 java.util.ArrayList) binds: [B:100:0x0452, B:110:0x04e5, B:12:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x04e7: PHI (r28v14 java.lang.String) = (r28v10 java.lang.String), (r28v10 java.lang.String), (r28v15 java.lang.String) binds: [B:100:0x0452, B:110:0x04e5, B:12:0x007d] A[DONT_GENERATE, DONT_INLINE]
      0x04e7: PHI (r29v14 int) = (r29v10 int), (r29v10 int), (r29v15 int) binds: [B:100:0x0452, B:110:0x04e5, B:12:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:115:0x0514 A[DONT_INVERT, PHI: r2 r3 r7 r9 r12 r18 r28
      0x0514: PHI (r2v31 int) = (r2v30 int), (r2v32 int) binds: [B:114:0x0512, B:11:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0514: PHI (r3v22 u4j) = (r3v21 u4j), (r3v0 u4j) binds: [B:114:0x0512, B:11:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0514: PHI (r7v29 java.lang.String) = (r7v28 java.lang.String), (r7v30 java.lang.String) binds: [B:114:0x0512, B:11:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0514: PHI (r9v32 w6j) = (r9v30 w6j), (r9v33 w6j) binds: [B:114:0x0512, B:11:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0514: PHI (r12v25 jc3) = (r12v23 jc3), (r12v26 jc3) binds: [B:114:0x0512, B:11:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0514: PHI (r18v26 java.util.ArrayList) = (r18v24 java.util.ArrayList), (r18v27 java.util.ArrayList) binds: [B:114:0x0512, B:11:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0514: PHI (r28v16 java.lang.String) = (r28v14 java.lang.String), (r28v17 java.lang.String) binds: [B:114:0x0512, B:11:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x0516  */
    /* JADX WARN: Code duplicated, block: B:119:0x0528  */
    /* JADX WARN: Code duplicated, block: B:130:0x0588  */
    /* JADX WARN: Code duplicated, block: B:133:0x05ad A[PHI: r1 r3 r7 r9 r12
      0x05ad: PHI (r1v39 java.lang.String) = (r1v38 java.lang.String), (r1v40 java.lang.String) binds: [B:132:0x05ab, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x05ad: PHI (r3v26 u4j) = (r3v25 u4j), (r3v0 u4j) binds: [B:132:0x05ab, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x05ad: PHI (r7v41 java.lang.String) = (r7v39 java.lang.String), (r7v42 java.lang.String) binds: [B:132:0x05ab, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x05ad: PHI (r9v41 w6j) = (r9v39 w6j), (r9v42 w6j) binds: [B:132:0x05ab, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x05ad: PHI (r12v35 jc3) = (r12v32 jc3), (r12v36 jc3) binds: [B:132:0x05ab, B:7:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x01e2 A[PHI: r3 r9 r11 r12 r16 r17 r18
      0x01e2: PHI (r3v6 u4j) = (r3v5 u4j), (r3v0 u4j) binds: [B:24:0x01e0, B:19:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r9v4 w6j) = (r9v2 w6j), (r9v5 w6j) binds: [B:24:0x01e0, B:19:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r11v4 java.lang.String) = (r11v2 java.lang.String), (r11v5 java.lang.String) binds: [B:24:0x01e0, B:19:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r12v4 jc3) = (r12v2 jc3), (r12v5 jc3) binds: [B:24:0x01e0, B:19:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r16v3 boolean) = (r9v0 boolean), (r16v4 boolean) binds: [B:24:0x01e0, B:19:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r17v4 boolean) = (r12v0 boolean), (r17v5 boolean) binds: [B:24:0x01e0, B:19:0x0185] A[DONT_GENERATE, DONT_INLINE]
      0x01e2: PHI (r18v3 java.util.ArrayList) = (r18v1 java.util.ArrayList), (r18v4 java.util.ArrayList) binds: [B:24:0x01e0, B:19:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x01f6 A[PHI: r3 r9 r11 r12 r16 r17 r18
      0x01f6: PHI (r3v7 u4j) = (r3v6 u4j), (r3v0 u4j) binds: [B:26:0x01f4, B:18:0x0177] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r9v6 w6j) = (r9v4 w6j), (r9v7 w6j) binds: [B:26:0x01f4, B:18:0x0177] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r11v6 java.lang.String) = (r11v4 java.lang.String), (r11v7 java.lang.String) binds: [B:26:0x01f4, B:18:0x0177] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r12v6 jc3) = (r12v4 jc3), (r12v7 jc3) binds: [B:26:0x01f4, B:18:0x0177] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r16v5 boolean) = (r16v3 boolean), (r16v6 boolean) binds: [B:26:0x01f4, B:18:0x0177] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r17v6 boolean) = (r17v4 boolean), (r17v7 boolean) binds: [B:26:0x01f4, B:18:0x0177] A[DONT_GENERATE, DONT_INLINE]
      0x01f6: PHI (r18v5 java.util.ArrayList) = (r18v3 java.util.ArrayList), (r18v6 java.util.ArrayList) binds: [B:26:0x01f4, B:18:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x01ff A[PHI: r3 r9 r11 r12 r16 r17 r18
      0x01ff: PHI (r3v8 u4j) = (r3v7 u4j), (r3v0 u4j) binds: [B:28:0x01fd, B:17:0x0169] A[DONT_GENERATE, DONT_INLINE]
      0x01ff: PHI (r9v8 w6j) = (r9v6 w6j), (r9v9 w6j) binds: [B:28:0x01fd, B:17:0x0169] A[DONT_GENERATE, DONT_INLINE]
      0x01ff: PHI (r11v8 java.lang.String) = (r11v6 java.lang.String), (r11v9 java.lang.String) binds: [B:28:0x01fd, B:17:0x0169] A[DONT_GENERATE, DONT_INLINE]
      0x01ff: PHI (r12v8 jc3) = (r12v6 jc3), (r12v9 jc3) binds: [B:28:0x01fd, B:17:0x0169] A[DONT_GENERATE, DONT_INLINE]
      0x01ff: PHI (r16v7 boolean) = (r16v5 boolean), (r16v9 boolean) binds: [B:28:0x01fd, B:17:0x0169] A[DONT_GENERATE, DONT_INLINE]
      0x01ff: PHI (r17v8 boolean) = (r17v6 boolean), (r17v9 boolean) binds: [B:28:0x01fd, B:17:0x0169] A[DONT_GENERATE, DONT_INLINE]
      0x01ff: PHI (r18v7 java.util.ArrayList) = (r18v5 java.util.ArrayList), (r18v8 java.util.ArrayList) binds: [B:28:0x01fd, B:17:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0205  */
    /* JADX WARN: Code duplicated, block: B:34:0x021c  */
    /* JADX WARN: Code duplicated, block: B:36:0x022e  */
    /* JADX WARN: Code duplicated, block: B:40:0x023b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0243  */
    /* JADX WARN: Code duplicated, block: B:44:0x024a  */
    /* JADX WARN: Code duplicated, block: B:47:0x026a  */
    /* JADX WARN: Code duplicated, block: B:48:0x026d  */
    /* JADX WARN: Code duplicated, block: B:55:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:60:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:62:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:64:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x031f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0325  */
    /* JADX WARN: Code duplicated, block: B:70:0x0328  */
    /* JADX WARN: Code duplicated, block: B:73:0x0330  */
    /* JADX WARN: Code duplicated, block: B:76:0x034b  */
    /* JADX WARN: Code duplicated, block: B:78:0x037c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0393  */
    /* JADX WARN: Code duplicated, block: B:85:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:98:0x0442  */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.Object, java.lang.String, java.util.Iterator, java.util.Map, w6j] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0391 -> B:87:0x03bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x03b9 -> B:86:0x03bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x03eb -> B:92:0x040c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r52) {
        /*
            Method dump skipped, instruction units count: 1508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4j.x(java.lang.Object):java.lang.Object");
    }
}
