package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class w4j extends ojg implements gt5 {
    public Map A;
    public String B;
    public String C;
    public List D;
    public Iterator E;
    public List F;
    public List G;
    public Map H;
    public Iterator I;
    public Object J;
    public Iterator K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public byte P;
    public final /* synthetic */ w6j Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ Integer S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Integer U;
    public final /* synthetic */ Boolean V;
    public final /* synthetic */ String W;
    public final /* synthetic */ int X;
    public final /* synthetic */ List Y;
    public final /* synthetic */ ArrayList Z;
    public final /* synthetic */ Set a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ LinkedHashMap d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ String f0;
    public final /* synthetic */ f4j g0;
    public final /* synthetic */ LinkedHashMap h0;
    public final /* synthetic */ ArrayList i0;
    public Map w;
    public w6j x;
    public String y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4j(w6j w6jVar, String str, Integer num, String str2, Integer num2, Boolean bool, String str3, int i, List list, ArrayList arrayList, Set set, String str4, boolean z, LinkedHashMap linkedHashMap, boolean z2, String str5, f4j f4jVar, LinkedHashMap linkedHashMap2, ArrayList arrayList2, ja3 ja3Var) {
        super(1, ja3Var);
        this.Q = w6jVar;
        this.R = str;
        this.S = num;
        this.T = str2;
        this.U = num2;
        this.V = bool;
        this.W = str3;
        this.X = i;
        this.Y = list;
        this.Z = arrayList;
        this.a0 = set;
        this.b0 = str4;
        this.c0 = z;
        this.d0 = linkedHashMap;
        this.e0 = z2;
        this.f0 = str5;
        this.g0 = f4jVar;
        this.h0 = linkedHashMap2;
        this.i0 = arrayList2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((w4j) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new w4j(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:140:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:143:0x0719  */
    /* JADX WARN: Code duplicated, block: B:146:0x076f  */
    /* JADX WARN: Code duplicated, block: B:209:0x076c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0230 A[PHI: r3 r11 r13 r16 r21
      0x0230: PHI (r3v4 w4j) = (r3v3 w4j), (r3v0 w4j) binds: [B:24:0x022e, B:19:0x01e4] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r11v4 java.lang.String) = (r11v2 java.lang.String), (r11v5 java.lang.String) binds: [B:24:0x022e, B:19:0x01e4] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r13v4 jc3) = (r13v2 jc3), (r13v5 jc3) binds: [B:24:0x022e, B:19:0x01e4] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r16v4 boolean) = (r13v0 boolean), (r16v5 boolean) binds: [B:24:0x022e, B:19:0x01e4] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r21v3 woi) = (r11v0 woi), (r21v4 woi) binds: [B:24:0x022e, B:19:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0240 A[PHI: r3 r11 r13 r16 r21
      0x0240: PHI (r3v5 w4j) = (r3v4 w4j), (r3v0 w4j) binds: [B:26:0x023e, B:18:0x01d9] A[DONT_GENERATE, DONT_INLINE]
      0x0240: PHI (r11v6 java.lang.String) = (r11v4 java.lang.String), (r11v7 java.lang.String) binds: [B:26:0x023e, B:18:0x01d9] A[DONT_GENERATE, DONT_INLINE]
      0x0240: PHI (r13v6 jc3) = (r13v4 jc3), (r13v7 jc3) binds: [B:26:0x023e, B:18:0x01d9] A[DONT_GENERATE, DONT_INLINE]
      0x0240: PHI (r16v6 boolean) = (r16v4 boolean), (r16v7 boolean) binds: [B:26:0x023e, B:18:0x01d9] A[DONT_GENERATE, DONT_INLINE]
      0x0240: PHI (r21v5 woi) = (r21v3 woi), (r21v6 woi) binds: [B:26:0x023e, B:18:0x01d9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0249 A[PHI: r3 r11 r13 r16 r21
      0x0249: PHI (r3v6 w4j) = (r3v5 w4j), (r3v0 w4j) binds: [B:28:0x0247, B:17:0x01ce] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r11v8 java.lang.String) = (r11v6 java.lang.String), (r11v9 java.lang.String) binds: [B:28:0x0247, B:17:0x01ce] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r13v8 jc3) = (r13v6 jc3), (r13v9 jc3) binds: [B:28:0x0247, B:17:0x01ce] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r16v8 boolean) = (r16v6 boolean), (r16v9 boolean) binds: [B:28:0x0247, B:17:0x01ce] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r21v7 woi) = (r21v5 woi), (r21v8 woi) binds: [B:28:0x0247, B:17:0x01ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0256 A[PHI: r0 r3 r11 r13 r16 r21
      0x0256: PHI (r0v12 java.lang.Object) = (r0v11 java.lang.Object), (r0v19 java.lang.Object) binds: [B:30:0x0254, B:16:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x0256: PHI (r3v7 w4j) = (r3v6 w4j), (r3v0 w4j) binds: [B:30:0x0254, B:16:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x0256: PHI (r11v10 java.lang.String) = (r11v8 java.lang.String), (r11v11 java.lang.String) binds: [B:30:0x0254, B:16:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x0256: PHI (r13v10 jc3) = (r13v8 jc3), (r13v11 jc3) binds: [B:30:0x0254, B:16:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x0256: PHI (r16v10 boolean) = (r16v8 boolean), (r16v11 boolean) binds: [B:30:0x0254, B:16:0x01c1] A[DONT_GENERATE, DONT_INLINE]
      0x0256: PHI (r21v9 woi) = (r21v7 woi), (r21v10 woi) binds: [B:30:0x0254, B:16:0x01c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0266  */
    /* JADX WARN: Code duplicated, block: B:37:0x0276 A[LOOP:5: B:35:0x0270->B:37:0x0276, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x029f  */
    /* JADX WARN: Code duplicated, block: B:43:0x02c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:45:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:46:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:53:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0301  */
    /* JADX WARN: Code duplicated, block: B:61:0x0308  */
    /* JADX WARN: Code duplicated, block: B:62:0x030d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0323  */
    /* JADX WARN: Code duplicated, block: B:68:0x0329  */
    /* JADX WARN: Code duplicated, block: B:69:0x032e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0369  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x06c6 -> B:92:0x04c3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x077c -> B:138:0x06db). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x087c -> B:165:0x087f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:167:0x088f -> B:166:0x0883). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r53) {
        /*
            Method dump skipped, instruction units count: 2522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w4j.x(java.lang.Object):java.lang.Object");
    }
}
