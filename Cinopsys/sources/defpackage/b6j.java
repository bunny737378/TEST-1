package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b6j extends ojg implements gt5 {
    public final /* synthetic */ w6j A;
    public final /* synthetic */ String B;
    public final /* synthetic */ int C;
    public final /* synthetic */ int D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ lv4 F;
    public final /* synthetic */ String G;
    public final /* synthetic */ int H;
    public boolean w;
    public boolean x;
    public boolean y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6j(w6j w6jVar, String str, int i, int i2, boolean z, lv4 lv4Var, String str2, int i3, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = w6jVar;
        this.B = str;
        this.C = i;
        this.D = i2;
        this.E = z;
        this.F = lv4Var;
        this.G = str2;
        this.H = i3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((b6j) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new b6j(this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x011b  */
    /* JADX WARN: Code duplicated, block: B:27:0x011f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0124  */
    /* JADX WARN: Code duplicated, block: B:30:0x0128  */
    /* JADX WARN: Code duplicated, block: B:34:0x013d A[DONT_INVERT, PHI: r5 r7 r13 r15 r24
      0x013d: PHI (r5v4 b6j) = (r5v3 b6j), (r5v0 b6j) binds: [B:33:0x013b, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r7v4 jc3) = (r7v2 jc3), (r7v5 jc3) binds: [B:33:0x013b, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r13v3 java.lang.String) = (r3v0 java.lang.String), (r13v4 java.lang.String) binds: [B:33:0x013b, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r15v4 int) = (r15v2 int), (r15v5 int) binds: [B:33:0x013b, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r24v3 w6j) = (r7v0 w6j), (r24v4 w6j) binds: [B:33:0x013b, B:19:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x013f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0154  */
    /* JADX WARN: Code duplicated, block: B:40:0x0159  */
    /* JADX WARN: Code duplicated, block: B:44:0x0166 A[PHI: r5 r6 r7 r13 r15 r24
      0x0166: PHI (r5v5 b6j) = (r5v3 b6j), (r5v4 b6j), (r5v4 b6j), (r5v0 b6j) binds: [B:43:0x0165, B:41:0x0161, B:38:0x0155, B:18:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x0166: PHI (r6v5 ja3) = (r6v2 ja3), (r6v3 ja3), (r6v4 ja3), (r6v6 ja3) binds: [B:43:0x0165, B:41:0x0161, B:38:0x0155, B:18:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x0166: PHI (r7v6 jc3) = (r7v2 jc3), (r7v4 jc3), (r7v4 jc3), (r7v7 jc3) binds: [B:43:0x0165, B:41:0x0161, B:38:0x0155, B:18:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x0166: PHI (r13v5 java.lang.String) = (r3v0 java.lang.String), (r13v3 java.lang.String), (r13v3 java.lang.String), (r13v6 java.lang.String) binds: [B:43:0x0165, B:41:0x0161, B:38:0x0155, B:18:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x0166: PHI (r15v6 int) = (r15v2 int), (r15v4 int), (r15v4 int), (r15v7 int) binds: [B:43:0x0165, B:41:0x0161, B:38:0x0155, B:18:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x0166: PHI (r24v5 w6j) = (r7v0 w6j), (r24v3 w6j), (r24v3 w6j), (r24v6 w6j) binds: [B:43:0x0165, B:41:0x0161, B:38:0x0155, B:18:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x016a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0173 A[PHI: r5 r6 r7 r13 r15 r24
      0x0173: PHI (r5v6 b6j) = (r5v5 b6j), (r5v5 b6j), (r5v0 b6j) binds: [B:45:0x0168, B:47:0x0171, B:17:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r6v7 ja3) = (r6v5 ja3), (r6v5 ja3), (r6v8 ja3) binds: [B:45:0x0168, B:47:0x0171, B:17:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r7v8 jc3) = (r7v6 jc3), (r7v6 jc3), (r7v9 jc3) binds: [B:45:0x0168, B:47:0x0171, B:17:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r13v7 java.lang.String) = (r13v5 java.lang.String), (r13v5 java.lang.String), (r13v8 java.lang.String) binds: [B:45:0x0168, B:47:0x0171, B:17:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r15v8 int) = (r15v6 int), (r15v6 int), (r15v9 int) binds: [B:45:0x0168, B:47:0x0171, B:17:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r24v7 w6j) = (r24v5 w6j), (r24v5 w6j), (r24v8 w6j) binds: [B:45:0x0168, B:47:0x0171, B:17:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0185 A[PHI: r5 r6 r7 r13 r15 r24
      0x0185: PHI (r5v9 b6j) = (r5v8 b6j), (r5v0 b6j) binds: [B:49:0x0183, B:16:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r6v9 ja3) = (r6v7 ja3), (r6v10 ja3) binds: [B:49:0x0183, B:16:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r7v10 jc3) = (r7v8 jc3), (r7v11 jc3) binds: [B:49:0x0183, B:16:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r13v9 java.lang.String) = (r13v7 java.lang.String), (r13v10 java.lang.String) binds: [B:49:0x0183, B:16:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r15v10 int) = (r15v8 int), (r15v11 int) binds: [B:49:0x0183, B:16:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r24v9 w6j) = (r24v7 w6j), (r24v10 w6j) binds: [B:49:0x0183, B:16:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x018e A[PHI: r1 r5 r6 r7 r13 r15 r24
      0x018e: PHI (r1v23 java.lang.Object) = (r1v22 java.lang.Object), (r1v26 java.lang.Object) binds: [B:51:0x018c, B:15:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x018e: PHI (r5v10 b6j) = (r5v9 b6j), (r5v0 b6j) binds: [B:51:0x018c, B:15:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x018e: PHI (r6v11 ja3) = (r6v9 ja3), (r6v12 ja3) binds: [B:51:0x018c, B:15:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x018e: PHI (r7v12 jc3) = (r7v10 jc3), (r7v13 jc3) binds: [B:51:0x018c, B:15:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x018e: PHI (r13v11 java.lang.String) = (r13v9 java.lang.String), (r13v12 java.lang.String) binds: [B:51:0x018c, B:15:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x018e: PHI (r15v12 int) = (r15v10 int), (r15v13 int) binds: [B:51:0x018c, B:15:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x018e: PHI (r24v11 w6j) = (r24v9 w6j), (r24v12 w6j) binds: [B:51:0x018c, B:15:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x019a A[PHI: r5 r6 r7 r13 r15 r24
      0x019a: PHI (r5v11 b6j) = (r5v10 b6j), (r5v0 b6j) binds: [B:53:0x0198, B:14:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r6v13 ja3) = (r6v11 ja3), (r6v14 ja3) binds: [B:53:0x0198, B:14:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r7v14 jc3) = (r7v12 jc3), (r7v15 jc3) binds: [B:53:0x0198, B:14:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r13v13 java.lang.String) = (r13v11 java.lang.String), (r13v14 java.lang.String) binds: [B:53:0x0198, B:14:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r15v14 int) = (r15v12 int), (r15v15 int) binds: [B:53:0x0198, B:14:0x00a5] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r24v13 w6j) = (r24v11 w6j), (r24v14 w6j) binds: [B:53:0x0198, B:14:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x01a4 A[PHI: r0 r5 r6 r7 r13 r15 r24
      0x01a4: PHI (r0v2 java.lang.Object) = (r0v1 java.lang.Object), (r0v5 java.lang.Object) binds: [B:55:0x01a2, B:13:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r5v12 b6j) = (r5v11 b6j), (r5v0 b6j) binds: [B:55:0x01a2, B:13:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r6v15 ja3) = (r6v13 ja3), (r6v16 ja3) binds: [B:55:0x01a2, B:13:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r7v16 jc3) = (r7v14 jc3), (r7v17 jc3) binds: [B:55:0x01a2, B:13:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r13v15 java.lang.String) = (r13v13 java.lang.String), (r13v16 java.lang.String) binds: [B:55:0x01a2, B:13:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r15v16 int) = (r15v14 int), (r15v17 int) binds: [B:55:0x01a2, B:13:0x0097] A[DONT_GENERATE, DONT_INLINE]
      0x01a4: PHI (r24v15 w6j) = (r24v13 w6j), (r24v16 w6j) binds: [B:55:0x01a2, B:13:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x01b0 A[PHI: r5 r6 r7 r13 r15 r24
      0x01b0: PHI (r5v13 b6j) = (r5v12 b6j), (r5v0 b6j) binds: [B:57:0x01ae, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r6v17 ja3) = (r6v15 ja3), (r6v19 ja3) binds: [B:57:0x01ae, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r7v18 jc3) = (r7v16 jc3), (r7v19 jc3) binds: [B:57:0x01ae, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r13v17 java.lang.String) = (r13v15 java.lang.String), (r13v18 java.lang.String) binds: [B:57:0x01ae, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r15v18 int) = (r15v16 int), (r15v19 int) binds: [B:57:0x01ae, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r24v17 w6j) = (r24v15 w6j), (r24v18 w6j) binds: [B:57:0x01ae, B:12:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x01db A[PHI: r0 r5 r6 r7 r15 r17 r20 r24
      0x01db: PHI (r0v9 java.lang.Object) = (r0v8 java.lang.Object), (r0v15 java.lang.Object) binds: [B:59:0x01d9, B:11:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r5v14 b6j) = (r5v13 b6j), (r5v0 b6j) binds: [B:59:0x01d9, B:11:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r6v20 boolean) = (r6v18 boolean), (r6v21 boolean) binds: [B:59:0x01d9, B:11:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r7v20 jc3) = (r7v18 jc3), (r7v21 jc3) binds: [B:59:0x01d9, B:11:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r15v20 int) = (r15v18 int), (r15v21 int) binds: [B:59:0x01d9, B:11:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r17v2 java.lang.String) = (r17v1 java.lang.String), (r17v3 java.lang.String) binds: [B:59:0x01d9, B:11:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r20v1 ja3) = (r20v0 ja3), (r20v2 ja3) binds: [B:59:0x01d9, B:11:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x01db: PHI (r24v19 w6j) = (r24v17 w6j), (r24v20 w6j) binds: [B:59:0x01d9, B:11:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fd A[PHI: r0 r5 r6 r7 r10 r15 r17 r20 r24
      0x01fd: PHI (r0v16 utg) = (r0v14 utg), (r0v19 utg) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r5v15 b6j) = (r5v14 b6j), (r5v0 b6j) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r6v22 boolean) = (r6v20 boolean), (r6v23 boolean) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r7v22 jc3) = (r7v20 jc3), (r7v23 jc3) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r10v4 boolean) = (r10v2 boolean), (r10v5 boolean) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r15v22 int) = (r15v20 int), (r15v23 int) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r17v4 java.lang.String) = (r17v2 java.lang.String), (r17v5 java.lang.String) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r20v3 ja3) = (r20v1 ja3), (r20v4 ja3) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x01fd: PHI (r24v21 w6j) = (r24v19 w6j), (r24v22 w6j) binds: [B:65:0x01fb, B:10:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0214 A[PHI: r0 r6 r7 r8 r10 r15 r17 r20 r24
      0x0214: PHI (r0v20 java.lang.Object) = (r0v17 java.lang.Object), (r0v28 java.lang.Object) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r6v24 boolean) = (r6v22 boolean), (r6v25 boolean) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r7v24 jc3) = (r7v22 jc3), (r7v25 jc3) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r8v2 b6j) = (r8v1 b6j), (r8v3 b6j) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r10v6 boolean) = (r10v4 boolean), (r10v8 boolean) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r15v24 int) = (r15v22 int), (r15v27 int) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r17v6 java.lang.String) = (r17v4 java.lang.String), (r17v8 java.lang.String) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r20v5 ja3) = (r20v3 ja3), (r20v6 ja3) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0214: PHI (r24v23 w6j) = (r24v21 w6j), (r24v24 w6j) binds: [B:67:0x0212, B:9:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x021c  */
    /* JADX WARN: Code duplicated, block: B:71:0x021e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0247  */
    /* JADX WARN: Code duplicated, block: B:77:0x0251  */
    /* JADX WARN: Code duplicated, block: B:78:0x0253  */
    /* JADX WARN: Code duplicated, block: B:80:0x0256 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0286  */
    /* JADX WARN: Code duplicated, block: B:88:0x02d2 A[RETURN] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        jc3 jc3Var;
        ja3 ja3Var;
        lv4 lv4Var;
        String str;
        Object objM0;
        int i2;
        Object objY;
        Object objK;
        Object objL;
        ja3 ja3Var2;
        String str2;
        boolean z;
        Object objM1;
        boolean z2;
        utg utgVar;
        Object objH;
        b6j b6jVar;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        boolean z5;
        Object objM2;
        boolean z6;
        boolean z7;
        boolean z8;
        w6j w6jVar;
        Object objD;
        boolean z9;
        bug bugVar;
        wv0 wv0Var;
        vtg vtgVar;
        b6j b6jVar2 = this;
        w6j w6jVar2 = b6jVar2.A;
        utg utgVar2 = w6jVar2.g;
        v2j v2jVar = w6jVar2.o;
        rud rudVar = w6jVar2.d;
        ate ateVar = w6jVar2.c;
        wu4 wu4Var = w6jVar2.e;
        byte b = b6jVar2.z;
        woi woiVar = woi.a;
        int i5 = b6jVar2.D;
        int i6 = b6jVar2.C;
        String str3 = b6jVar2.B;
        jc3 jc3Var2 = jc3.q;
        switch (b) {
            case 0:
                d26.N(obj);
                b6jVar2.z = (byte) 1;
                i = i6;
                jc3Var = jc3Var2;
                Object objC = wu4Var.C(b6jVar2.C, b6jVar2.D, this, b6jVar2.B, null, false);
                b6jVar2 = this;
                if (objC != jc3Var) {
                    if (b6jVar2.E) {
                        lv4Var = b6jVar2.F;
                        if (lv4Var != null) {
                            str = lv4Var.h;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            gu3 gu3Var = gu3.a;
                            if (gu3.r(b6jVar2.G, lv4Var.h)) {
                            }
                        }
                        b6jVar2.z = (byte) 2;
                        if (rudVar.d(i, b6jVar2, str3) != jc3Var) {
                            if (i == 0) {
                                b6jVar2.z = (byte) 3;
                                ja3Var = null;
                                objM0 = leg.M0(b6jVar2, new rbc(str3, ja3Var, (byte) 27), ateVar.a, false, true);
                                if (objM0 != jc3Var) {
                                    objM0 = woiVar;
                                }
                                if (objM0 != jc3Var) {
                                    i2 = b6jVar2.H;
                                    if (i2 > 0) {
                                        b6jVar2.z = (byte) 5;
                                        if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                                            b6jVar2.z = (byte) 6;
                                            b6j b6jVar3 = b6jVar2;
                                            objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar3, b6jVar3.B);
                                            b6jVar2 = b6jVar3;
                                            if (objY != jc3Var) {
                                                b6jVar2.z = (byte) 7;
                                                objK = wu4Var.k(i, b6jVar2, str3);
                                                if (objK != jc3Var) {
                                                    b6jVar2.z = (byte) 8;
                                                    if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                                        b6jVar2.z = (byte) 9;
                                                        objL = wu4Var.l(str3, b6jVar2);
                                                        if (objL != jc3Var) {
                                                            b6jVar2.z = (byte) 10;
                                                            if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                                Integer num = new Integer(i);
                                                                Integer num2 = new Integer(i5);
                                                                b6jVar2.z = (byte) 11;
                                                                ja3Var2 = ja3Var;
                                                                str2 = str3;
                                                                z = true;
                                                                objM1 = leg.M0(b6jVar2, new hrg(str2, num, num2, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                                if (objM1 != jc3Var) {
                                                                    if (((Number) objM1).intValue() > 0) {
                                                                        z2 = z;
                                                                    } else {
                                                                        z2 = false;
                                                                    }
                                                                    vh9 vh9Var = wh9.Companion;
                                                                    b6jVar2.w = z2;
                                                                    b6jVar2.z = (byte) 12;
                                                                    utgVar = utgVar2;
                                                                    if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                                        vh9 vh9Var2 = wh9.Companion;
                                                                        b6jVar2.w = z2;
                                                                        b6jVar2.z = (byte) 13;
                                                                        objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                                        b6jVar = b6jVar2;
                                                                        if (objH != jc3Var) {
                                                                            if (((Number) objH).intValue() > 0) {
                                                                                z3 = z;
                                                                            } else {
                                                                                z3 = false;
                                                                            }
                                                                            b6jVar.w = z2;
                                                                            b6jVar.x = z3;
                                                                            b6jVar.z = (byte) 14;
                                                                            z4 = z;
                                                                            int i7 = i;
                                                                            i3 = i7;
                                                                            i4 = i5;
                                                                            z5 = false;
                                                                            objM2 = leg.M0(b6jVar, new du4(str2, i7, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                            if (objM2 != jc3Var) {
                                                                                z6 = z2;
                                                                                z7 = z3;
                                                                                if (((Number) objM2).intValue() > 0) {
                                                                                    z8 = z4;
                                                                                } else {
                                                                                    z8 = z5;
                                                                                }
                                                                                if (z7 || z8 || z6) {
                                                                                    ja3 ja3Var3 = null;
                                                                                    w6jVar = w6jVar2;
                                                                                    z5j z5jVar = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var3, (byte) 0);
                                                                                    z5j z5jVar2 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var3, (byte) 1);
                                                                                    b6jVar.w = z6;
                                                                                    b6jVar.x = z7;
                                                                                    b6jVar.y = z8;
                                                                                    b6jVar.z = (byte) 15;
                                                                                    objD = w6jVar.d(z5jVar, z5jVar2, b6jVar);
                                                                                    if (objD != jc3Var) {
                                                                                        z9 = z6;
                                                                                        String str4 = (String) objD;
                                                                                        bugVar = w6jVar.h;
                                                                                        wv0Var = w6jVar.a;
                                                                                        vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str4, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                                        b6jVar.w = z9;
                                                                                        b6jVar.x = z7;
                                                                                        b6jVar.y = z8;
                                                                                        b6jVar.z = (byte) 16;
                                                                                        if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                return woiVar;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b6jVar2.z = (byte) 6;
                                        b6j b6jVar4 = b6jVar2;
                                        objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar4, b6jVar4.B);
                                        b6jVar2 = b6jVar4;
                                        if (objY != jc3Var) {
                                            b6jVar2.z = (byte) 7;
                                            objK = wu4Var.k(i, b6jVar2, str3);
                                            if (objK != jc3Var) {
                                                b6jVar2.z = (byte) 8;
                                                if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                                    b6jVar2.z = (byte) 9;
                                                    objL = wu4Var.l(str3, b6jVar2);
                                                    if (objL != jc3Var) {
                                                        b6jVar2.z = (byte) 10;
                                                        if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                            Integer num3 = new Integer(i);
                                                            Integer num4 = new Integer(i5);
                                                            b6jVar2.z = (byte) 11;
                                                            ja3Var2 = ja3Var;
                                                            str2 = str3;
                                                            z = true;
                                                            objM1 = leg.M0(b6jVar2, new hrg(str2, num3, num4, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                            if (objM1 != jc3Var) {
                                                                if (((Number) objM1).intValue() > 0) {
                                                                    z2 = z;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                vh9 vh9Var3 = wh9.Companion;
                                                                b6jVar2.w = z2;
                                                                b6jVar2.z = (byte) 12;
                                                                utgVar = utgVar2;
                                                                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                                    vh9 vh9Var4 = wh9.Companion;
                                                                    b6jVar2.w = z2;
                                                                    b6jVar2.z = (byte) 13;
                                                                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                                    b6jVar = b6jVar2;
                                                                    if (objH != jc3Var) {
                                                                        if (((Number) objH).intValue() > 0) {
                                                                            z3 = z;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        b6jVar.w = z2;
                                                                        b6jVar.x = z3;
                                                                        b6jVar.z = (byte) 14;
                                                                        z4 = z;
                                                                        int i8 = i;
                                                                        i3 = i8;
                                                                        i4 = i5;
                                                                        z5 = false;
                                                                        objM2 = leg.M0(b6jVar, new du4(str2, i8, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                        if (objM2 != jc3Var) {
                                                                            z6 = z2;
                                                                            z7 = z3;
                                                                            if (((Number) objM2).intValue() > 0) {
                                                                                z8 = z4;
                                                                            } else {
                                                                                z8 = z5;
                                                                            }
                                                                            if (z7) {
                                                                            }
                                                                            ja3 ja3Var4 = null;
                                                                            w6jVar = w6jVar2;
                                                                            z5j z5jVar3 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var4, (byte) 0);
                                                                            z5j z5jVar4 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var4, (byte) 1);
                                                                            b6jVar.w = z6;
                                                                            b6jVar.x = z7;
                                                                            b6jVar.y = z8;
                                                                            b6jVar.z = (byte) 15;
                                                                            objD = w6jVar.d(z5jVar3, z5jVar4, b6jVar);
                                                                            if (objD != jc3Var) {
                                                                                z9 = z6;
                                                                                String str5 = (String) objD;
                                                                                bugVar = w6jVar.h;
                                                                                wv0Var = w6jVar.a;
                                                                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str5, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                                b6jVar.w = z9;
                                                                                b6jVar.x = z7;
                                                                                b6jVar.y = z8;
                                                                                b6jVar.z = (byte) 16;
                                                                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                                    return woiVar;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                ja3Var = null;
                                b6jVar2.z = (byte) 4;
                                if (ateVar.e(str3, b6jVar2) != jc3Var) {
                                    i2 = b6jVar2.H;
                                    if (i2 > 0) {
                                        b6jVar2.z = (byte) 5;
                                        if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                                            b6jVar2.z = (byte) 6;
                                            b6j b6jVar5 = b6jVar2;
                                            objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar5, b6jVar5.B);
                                            b6jVar2 = b6jVar5;
                                            if (objY != jc3Var) {
                                                b6jVar2.z = (byte) 7;
                                                objK = wu4Var.k(i, b6jVar2, str3);
                                                if (objK != jc3Var) {
                                                    b6jVar2.z = (byte) 8;
                                                    if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                                        b6jVar2.z = (byte) 9;
                                                        objL = wu4Var.l(str3, b6jVar2);
                                                        if (objL != jc3Var) {
                                                            b6jVar2.z = (byte) 10;
                                                            if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                                Integer num5 = new Integer(i);
                                                                Integer num6 = new Integer(i5);
                                                                b6jVar2.z = (byte) 11;
                                                                ja3Var2 = ja3Var;
                                                                str2 = str3;
                                                                z = true;
                                                                objM1 = leg.M0(b6jVar2, new hrg(str2, num5, num6, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                                if (objM1 != jc3Var) {
                                                                    if (((Number) objM1).intValue() > 0) {
                                                                        z2 = z;
                                                                    } else {
                                                                        z2 = false;
                                                                    }
                                                                    vh9 vh9Var5 = wh9.Companion;
                                                                    b6jVar2.w = z2;
                                                                    b6jVar2.z = (byte) 12;
                                                                    utgVar = utgVar2;
                                                                    if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                                        vh9 vh9Var6 = wh9.Companion;
                                                                        b6jVar2.w = z2;
                                                                        b6jVar2.z = (byte) 13;
                                                                        objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                                        b6jVar = b6jVar2;
                                                                        if (objH != jc3Var) {
                                                                            if (((Number) objH).intValue() > 0) {
                                                                                z3 = z;
                                                                            } else {
                                                                                z3 = false;
                                                                            }
                                                                            b6jVar.w = z2;
                                                                            b6jVar.x = z3;
                                                                            b6jVar.z = (byte) 14;
                                                                            z4 = z;
                                                                            int i9 = i;
                                                                            i3 = i9;
                                                                            i4 = i5;
                                                                            z5 = false;
                                                                            objM2 = leg.M0(b6jVar, new du4(str2, i9, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                            if (objM2 != jc3Var) {
                                                                                z6 = z2;
                                                                                z7 = z3;
                                                                                if (((Number) objM2).intValue() > 0) {
                                                                                    z8 = z4;
                                                                                } else {
                                                                                    z8 = z5;
                                                                                }
                                                                                if (z7) {
                                                                                }
                                                                                ja3 ja3Var5 = null;
                                                                                w6jVar = w6jVar2;
                                                                                z5j z5jVar5 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var5, (byte) 0);
                                                                                z5j z5jVar6 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var5, (byte) 1);
                                                                                b6jVar.w = z6;
                                                                                b6jVar.x = z7;
                                                                                b6jVar.y = z8;
                                                                                b6jVar.z = (byte) 15;
                                                                                objD = w6jVar.d(z5jVar5, z5jVar6, b6jVar);
                                                                                if (objD != jc3Var) {
                                                                                    z9 = z6;
                                                                                    String str6 = (String) objD;
                                                                                    bugVar = w6jVar.h;
                                                                                    wv0Var = w6jVar.a;
                                                                                    vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str6, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                                    b6jVar.w = z9;
                                                                                    b6jVar.x = z7;
                                                                                    b6jVar.y = z8;
                                                                                    b6jVar.z = (byte) 16;
                                                                                    if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                                        return woiVar;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b6jVar2.z = (byte) 6;
                                        b6j b6jVar6 = b6jVar2;
                                        objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar6, b6jVar6.B);
                                        b6jVar2 = b6jVar6;
                                        if (objY != jc3Var) {
                                            b6jVar2.z = (byte) 7;
                                            objK = wu4Var.k(i, b6jVar2, str3);
                                            if (objK != jc3Var) {
                                                b6jVar2.z = (byte) 8;
                                                if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                                    b6jVar2.z = (byte) 9;
                                                    objL = wu4Var.l(str3, b6jVar2);
                                                    if (objL != jc3Var) {
                                                        b6jVar2.z = (byte) 10;
                                                        if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                            Integer num7 = new Integer(i);
                                                            Integer num8 = new Integer(i5);
                                                            b6jVar2.z = (byte) 11;
                                                            ja3Var2 = ja3Var;
                                                            str2 = str3;
                                                            z = true;
                                                            objM1 = leg.M0(b6jVar2, new hrg(str2, num7, num8, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                            if (objM1 != jc3Var) {
                                                                if (((Number) objM1).intValue() > 0) {
                                                                    z2 = z;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                vh9 vh9Var7 = wh9.Companion;
                                                                b6jVar2.w = z2;
                                                                b6jVar2.z = (byte) 12;
                                                                utgVar = utgVar2;
                                                                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                                    vh9 vh9Var8 = wh9.Companion;
                                                                    b6jVar2.w = z2;
                                                                    b6jVar2.z = (byte) 13;
                                                                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                                    b6jVar = b6jVar2;
                                                                    if (objH != jc3Var) {
                                                                        if (((Number) objH).intValue() > 0) {
                                                                            z3 = z;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        b6jVar.w = z2;
                                                                        b6jVar.x = z3;
                                                                        b6jVar.z = (byte) 14;
                                                                        z4 = z;
                                                                        int i10 = i;
                                                                        i3 = i10;
                                                                        i4 = i5;
                                                                        z5 = false;
                                                                        objM2 = leg.M0(b6jVar, new du4(str2, i10, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                        if (objM2 != jc3Var) {
                                                                            z6 = z2;
                                                                            z7 = z3;
                                                                            if (((Number) objM2).intValue() > 0) {
                                                                                z8 = z4;
                                                                            } else {
                                                                                z8 = z5;
                                                                            }
                                                                            if (z7) {
                                                                            }
                                                                            ja3 ja3Var6 = null;
                                                                            w6jVar = w6jVar2;
                                                                            z5j z5jVar7 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var6, (byte) 0);
                                                                            z5j z5jVar8 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var6, (byte) 1);
                                                                            b6jVar.w = z6;
                                                                            b6jVar.x = z7;
                                                                            b6jVar.y = z8;
                                                                            b6jVar.z = (byte) 15;
                                                                            objD = w6jVar.d(z5jVar7, z5jVar8, b6jVar);
                                                                            if (objD != jc3Var) {
                                                                                z9 = z6;
                                                                                String str7 = (String) objD;
                                                                                bugVar = w6jVar.h;
                                                                                wv0Var = w6jVar.a;
                                                                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str7, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                                b6jVar.w = z9;
                                                                                b6jVar.x = z7;
                                                                                b6jVar.y = z8;
                                                                                b6jVar.z = (byte) 16;
                                                                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                                    return woiVar;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ja3Var = null;
                    i2 = b6jVar2.H;
                    if (i2 > 0) {
                        b6jVar2.z = (byte) 5;
                        if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                            b6jVar2.z = (byte) 6;
                            b6j b6jVar7 = b6jVar2;
                            objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar7, b6jVar7.B);
                            b6jVar2 = b6jVar7;
                            if (objY != jc3Var) {
                                b6jVar2.z = (byte) 7;
                                objK = wu4Var.k(i, b6jVar2, str3);
                                if (objK != jc3Var) {
                                    b6jVar2.z = (byte) 8;
                                    if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                        b6jVar2.z = (byte) 9;
                                        objL = wu4Var.l(str3, b6jVar2);
                                        if (objL != jc3Var) {
                                            b6jVar2.z = (byte) 10;
                                            if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                Integer num9 = new Integer(i);
                                                Integer num10 = new Integer(i5);
                                                b6jVar2.z = (byte) 11;
                                                ja3Var2 = ja3Var;
                                                str2 = str3;
                                                z = true;
                                                objM1 = leg.M0(b6jVar2, new hrg(str2, num9, num10, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                if (objM1 != jc3Var) {
                                                    if (((Number) objM1).intValue() > 0) {
                                                        z2 = z;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    vh9 vh9Var9 = wh9.Companion;
                                                    b6jVar2.w = z2;
                                                    b6jVar2.z = (byte) 12;
                                                    utgVar = utgVar2;
                                                    if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                        vh9 vh9Var10 = wh9.Companion;
                                                        b6jVar2.w = z2;
                                                        b6jVar2.z = (byte) 13;
                                                        objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                        b6jVar = b6jVar2;
                                                        if (objH != jc3Var) {
                                                            if (((Number) objH).intValue() > 0) {
                                                                z3 = z;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            b6jVar.w = z2;
                                                            b6jVar.x = z3;
                                                            b6jVar.z = (byte) 14;
                                                            z4 = z;
                                                            int i11 = i;
                                                            i3 = i11;
                                                            i4 = i5;
                                                            z5 = false;
                                                            objM2 = leg.M0(b6jVar, new du4(str2, i11, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                            if (objM2 != jc3Var) {
                                                                z6 = z2;
                                                                z7 = z3;
                                                                if (((Number) objM2).intValue() > 0) {
                                                                    z8 = z4;
                                                                } else {
                                                                    z8 = z5;
                                                                }
                                                                if (z7) {
                                                                }
                                                                ja3 ja3Var7 = null;
                                                                w6jVar = w6jVar2;
                                                                z5j z5jVar9 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var7, (byte) 0);
                                                                z5j z5jVar10 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var7, (byte) 1);
                                                                b6jVar.w = z6;
                                                                b6jVar.x = z7;
                                                                b6jVar.y = z8;
                                                                b6jVar.z = (byte) 15;
                                                                objD = w6jVar.d(z5jVar9, z5jVar10, b6jVar);
                                                                if (objD != jc3Var) {
                                                                    z9 = z6;
                                                                    String str8 = (String) objD;
                                                                    bugVar = w6jVar.h;
                                                                    wv0Var = w6jVar.a;
                                                                    vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str8, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                    b6jVar.w = z9;
                                                                    b6jVar.x = z7;
                                                                    b6jVar.y = z8;
                                                                    b6jVar.z = (byte) 16;
                                                                    if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                        return woiVar;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        b6jVar2.z = (byte) 6;
                        b6j b6jVar8 = b6jVar2;
                        objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar8, b6jVar8.B);
                        b6jVar2 = b6jVar8;
                        if (objY != jc3Var) {
                            b6jVar2.z = (byte) 7;
                            objK = wu4Var.k(i, b6jVar2, str3);
                            if (objK != jc3Var) {
                                b6jVar2.z = (byte) 8;
                                if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                    b6jVar2.z = (byte) 9;
                                    objL = wu4Var.l(str3, b6jVar2);
                                    if (objL != jc3Var) {
                                        b6jVar2.z = (byte) 10;
                                        if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                            Integer num11 = new Integer(i);
                                            Integer num12 = new Integer(i5);
                                            b6jVar2.z = (byte) 11;
                                            ja3Var2 = ja3Var;
                                            str2 = str3;
                                            z = true;
                                            objM1 = leg.M0(b6jVar2, new hrg(str2, num11, num12, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                            if (objM1 != jc3Var) {
                                                if (((Number) objM1).intValue() > 0) {
                                                    z2 = z;
                                                } else {
                                                    z2 = false;
                                                }
                                                vh9 vh9Var11 = wh9.Companion;
                                                b6jVar2.w = z2;
                                                b6jVar2.z = (byte) 12;
                                                utgVar = utgVar2;
                                                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                    vh9 vh9Var12 = wh9.Companion;
                                                    b6jVar2.w = z2;
                                                    b6jVar2.z = (byte) 13;
                                                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                    b6jVar = b6jVar2;
                                                    if (objH != jc3Var) {
                                                        if (((Number) objH).intValue() > 0) {
                                                            z3 = z;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        b6jVar.w = z2;
                                                        b6jVar.x = z3;
                                                        b6jVar.z = (byte) 14;
                                                        z4 = z;
                                                        int i12 = i;
                                                        i3 = i12;
                                                        i4 = i5;
                                                        z5 = false;
                                                        objM2 = leg.M0(b6jVar, new du4(str2, i12, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                        if (objM2 != jc3Var) {
                                                            z6 = z2;
                                                            z7 = z3;
                                                            if (((Number) objM2).intValue() > 0) {
                                                                z8 = z4;
                                                            } else {
                                                                z8 = z5;
                                                            }
                                                            if (z7) {
                                                            }
                                                            ja3 ja3Var8 = null;
                                                            w6jVar = w6jVar2;
                                                            z5j z5jVar11 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var8, (byte) 0);
                                                            z5j z5jVar12 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var8, (byte) 1);
                                                            b6jVar.w = z6;
                                                            b6jVar.x = z7;
                                                            b6jVar.y = z8;
                                                            b6jVar.z = (byte) 15;
                                                            objD = w6jVar.d(z5jVar11, z5jVar12, b6jVar);
                                                            if (objD != jc3Var) {
                                                                z9 = z6;
                                                                String str9 = (String) objD;
                                                                bugVar = w6jVar.h;
                                                                wv0Var = w6jVar.a;
                                                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str9, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                b6jVar.w = z9;
                                                                b6jVar.x = z7;
                                                                b6jVar.y = z8;
                                                                b6jVar.z = (byte) 16;
                                                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                    return woiVar;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                d26.N(obj);
                i = i6;
                jc3Var = jc3Var2;
                if (b6jVar2.E) {
                    lv4Var = b6jVar2.F;
                    if (lv4Var != null) {
                        str = lv4Var.h;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        gu3 gu3Var2 = gu3.a;
                        if (gu3.r(b6jVar2.G, lv4Var.h)) {
                        }
                        return jc3Var;
                    }
                    b6jVar2.z = (byte) 2;
                    if (rudVar.d(i, b6jVar2, str3) != jc3Var) {
                        if (i == 0) {
                            b6jVar2.z = (byte) 3;
                            ja3Var = null;
                            objM0 = leg.M0(b6jVar2, new rbc(str3, ja3Var, (byte) 27), ateVar.a, false, true);
                            if (objM0 != jc3Var) {
                                objM0 = woiVar;
                            }
                            if (objM0 != jc3Var) {
                                i2 = b6jVar2.H;
                                if (i2 > 0) {
                                    b6jVar2.z = (byte) 5;
                                    if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                                        b6jVar2.z = (byte) 6;
                                        b6j b6jVar9 = b6jVar2;
                                        objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar9, b6jVar9.B);
                                        b6jVar2 = b6jVar9;
                                        if (objY != jc3Var) {
                                            b6jVar2.z = (byte) 7;
                                            objK = wu4Var.k(i, b6jVar2, str3);
                                            if (objK != jc3Var) {
                                                b6jVar2.z = (byte) 8;
                                                if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                                    b6jVar2.z = (byte) 9;
                                                    objL = wu4Var.l(str3, b6jVar2);
                                                    if (objL != jc3Var) {
                                                        b6jVar2.z = (byte) 10;
                                                        if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                            Integer num13 = new Integer(i);
                                                            Integer num14 = new Integer(i5);
                                                            b6jVar2.z = (byte) 11;
                                                            ja3Var2 = ja3Var;
                                                            str2 = str3;
                                                            z = true;
                                                            objM1 = leg.M0(b6jVar2, new hrg(str2, num13, num14, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                            if (objM1 != jc3Var) {
                                                                if (((Number) objM1).intValue() > 0) {
                                                                    z2 = z;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                vh9 vh9Var13 = wh9.Companion;
                                                                b6jVar2.w = z2;
                                                                b6jVar2.z = (byte) 12;
                                                                utgVar = utgVar2;
                                                                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                                    vh9 vh9Var14 = wh9.Companion;
                                                                    b6jVar2.w = z2;
                                                                    b6jVar2.z = (byte) 13;
                                                                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                                    b6jVar = b6jVar2;
                                                                    if (objH != jc3Var) {
                                                                        if (((Number) objH).intValue() > 0) {
                                                                            z3 = z;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        b6jVar.w = z2;
                                                                        b6jVar.x = z3;
                                                                        b6jVar.z = (byte) 14;
                                                                        z4 = z;
                                                                        int i13 = i;
                                                                        i3 = i13;
                                                                        i4 = i5;
                                                                        z5 = false;
                                                                        objM2 = leg.M0(b6jVar, new du4(str2, i13, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                        if (objM2 != jc3Var) {
                                                                            z6 = z2;
                                                                            z7 = z3;
                                                                            if (((Number) objM2).intValue() > 0) {
                                                                                z8 = z4;
                                                                            } else {
                                                                                z8 = z5;
                                                                            }
                                                                            if (z7) {
                                                                            }
                                                                            ja3 ja3Var9 = null;
                                                                            w6jVar = w6jVar2;
                                                                            z5j z5jVar13 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var9, (byte) 0);
                                                                            z5j z5jVar14 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var9, (byte) 1);
                                                                            b6jVar.w = z6;
                                                                            b6jVar.x = z7;
                                                                            b6jVar.y = z8;
                                                                            b6jVar.z = (byte) 15;
                                                                            objD = w6jVar.d(z5jVar13, z5jVar14, b6jVar);
                                                                            if (objD != jc3Var) {
                                                                                z9 = z6;
                                                                                String str10 = (String) objD;
                                                                                bugVar = w6jVar.h;
                                                                                wv0Var = w6jVar.a;
                                                                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str10, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                                b6jVar.w = z9;
                                                                                b6jVar.x = z7;
                                                                                b6jVar.y = z8;
                                                                                b6jVar.z = (byte) 16;
                                                                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                                    return woiVar;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    b6jVar2.z = (byte) 6;
                                    b6j b6jVar10 = b6jVar2;
                                    objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar10, b6jVar10.B);
                                    b6jVar2 = b6jVar10;
                                    if (objY != jc3Var) {
                                        b6jVar2.z = (byte) 7;
                                        objK = wu4Var.k(i, b6jVar2, str3);
                                        if (objK != jc3Var) {
                                            b6jVar2.z = (byte) 8;
                                            if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                                b6jVar2.z = (byte) 9;
                                                objL = wu4Var.l(str3, b6jVar2);
                                                if (objL != jc3Var) {
                                                    b6jVar2.z = (byte) 10;
                                                    if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                        Integer num15 = new Integer(i);
                                                        Integer num16 = new Integer(i5);
                                                        b6jVar2.z = (byte) 11;
                                                        ja3Var2 = ja3Var;
                                                        str2 = str3;
                                                        z = true;
                                                        objM1 = leg.M0(b6jVar2, new hrg(str2, num15, num16, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                        if (objM1 != jc3Var) {
                                                            if (((Number) objM1).intValue() > 0) {
                                                                z2 = z;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            vh9 vh9Var15 = wh9.Companion;
                                                            b6jVar2.w = z2;
                                                            b6jVar2.z = (byte) 12;
                                                            utgVar = utgVar2;
                                                            if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                                vh9 vh9Var16 = wh9.Companion;
                                                                b6jVar2.w = z2;
                                                                b6jVar2.z = (byte) 13;
                                                                objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                                b6jVar = b6jVar2;
                                                                if (objH != jc3Var) {
                                                                    if (((Number) objH).intValue() > 0) {
                                                                        z3 = z;
                                                                    } else {
                                                                        z3 = false;
                                                                    }
                                                                    b6jVar.w = z2;
                                                                    b6jVar.x = z3;
                                                                    b6jVar.z = (byte) 14;
                                                                    z4 = z;
                                                                    int i14 = i;
                                                                    i3 = i14;
                                                                    i4 = i5;
                                                                    z5 = false;
                                                                    objM2 = leg.M0(b6jVar, new du4(str2, i14, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                    if (objM2 != jc3Var) {
                                                                        z6 = z2;
                                                                        z7 = z3;
                                                                        if (((Number) objM2).intValue() > 0) {
                                                                            z8 = z4;
                                                                        } else {
                                                                            z8 = z5;
                                                                        }
                                                                        if (z7) {
                                                                        }
                                                                        ja3 ja3Var10 = null;
                                                                        w6jVar = w6jVar2;
                                                                        z5j z5jVar15 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var10, (byte) 0);
                                                                        z5j z5jVar16 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var10, (byte) 1);
                                                                        b6jVar.w = z6;
                                                                        b6jVar.x = z7;
                                                                        b6jVar.y = z8;
                                                                        b6jVar.z = (byte) 15;
                                                                        objD = w6jVar.d(z5jVar15, z5jVar16, b6jVar);
                                                                        if (objD != jc3Var) {
                                                                            z9 = z6;
                                                                            String str11 = (String) objD;
                                                                            bugVar = w6jVar.h;
                                                                            wv0Var = w6jVar.a;
                                                                            vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str11, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                            b6jVar.w = z9;
                                                                            b6jVar.x = z7;
                                                                            b6jVar.y = z8;
                                                                            b6jVar.z = (byte) 16;
                                                                            if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                                return woiVar;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            ja3Var = null;
                            b6jVar2.z = (byte) 4;
                            if (ateVar.e(str3, b6jVar2) != jc3Var) {
                                i2 = b6jVar2.H;
                                if (i2 > 0) {
                                    b6jVar2.z = (byte) 5;
                                    if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                                        b6jVar2.z = (byte) 6;
                                        b6j b6jVar11 = b6jVar2;
                                        objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar11, b6jVar11.B);
                                        b6jVar2 = b6jVar11;
                                        if (objY != jc3Var) {
                                            b6jVar2.z = (byte) 7;
                                            objK = wu4Var.k(i, b6jVar2, str3);
                                            if (objK != jc3Var) {
                                                b6jVar2.z = (byte) 8;
                                                if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                                    b6jVar2.z = (byte) 9;
                                                    objL = wu4Var.l(str3, b6jVar2);
                                                    if (objL != jc3Var) {
                                                        b6jVar2.z = (byte) 10;
                                                        if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                            Integer num17 = new Integer(i);
                                                            Integer num18 = new Integer(i5);
                                                            b6jVar2.z = (byte) 11;
                                                            ja3Var2 = ja3Var;
                                                            str2 = str3;
                                                            z = true;
                                                            objM1 = leg.M0(b6jVar2, new hrg(str2, num17, num18, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                            if (objM1 != jc3Var) {
                                                                if (((Number) objM1).intValue() > 0) {
                                                                    z2 = z;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                vh9 vh9Var17 = wh9.Companion;
                                                                b6jVar2.w = z2;
                                                                b6jVar2.z = (byte) 12;
                                                                utgVar = utgVar2;
                                                                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                                    vh9 vh9Var18 = wh9.Companion;
                                                                    b6jVar2.w = z2;
                                                                    b6jVar2.z = (byte) 13;
                                                                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                                    b6jVar = b6jVar2;
                                                                    if (objH != jc3Var) {
                                                                        if (((Number) objH).intValue() > 0) {
                                                                            z3 = z;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        b6jVar.w = z2;
                                                                        b6jVar.x = z3;
                                                                        b6jVar.z = (byte) 14;
                                                                        z4 = z;
                                                                        int i15 = i;
                                                                        i3 = i15;
                                                                        i4 = i5;
                                                                        z5 = false;
                                                                        objM2 = leg.M0(b6jVar, new du4(str2, i15, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                        if (objM2 != jc3Var) {
                                                                            z6 = z2;
                                                                            z7 = z3;
                                                                            if (((Number) objM2).intValue() > 0) {
                                                                                z8 = z4;
                                                                            } else {
                                                                                z8 = z5;
                                                                            }
                                                                            if (z7) {
                                                                            }
                                                                            ja3 ja3Var11 = null;
                                                                            w6jVar = w6jVar2;
                                                                            z5j z5jVar17 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var11, (byte) 0);
                                                                            z5j z5jVar18 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var11, (byte) 1);
                                                                            b6jVar.w = z6;
                                                                            b6jVar.x = z7;
                                                                            b6jVar.y = z8;
                                                                            b6jVar.z = (byte) 15;
                                                                            objD = w6jVar.d(z5jVar17, z5jVar18, b6jVar);
                                                                            if (objD != jc3Var) {
                                                                                z9 = z6;
                                                                                String str12 = (String) objD;
                                                                                bugVar = w6jVar.h;
                                                                                wv0Var = w6jVar.a;
                                                                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str12, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                                b6jVar.w = z9;
                                                                                b6jVar.x = z7;
                                                                                b6jVar.y = z8;
                                                                                b6jVar.z = (byte) 16;
                                                                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                                    return woiVar;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    b6jVar2.z = (byte) 6;
                                    b6j b6jVar12 = b6jVar2;
                                    objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar12, b6jVar12.B);
                                    b6jVar2 = b6jVar12;
                                    if (objY != jc3Var) {
                                        b6jVar2.z = (byte) 7;
                                        objK = wu4Var.k(i, b6jVar2, str3);
                                        if (objK != jc3Var) {
                                            b6jVar2.z = (byte) 8;
                                            if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                                b6jVar2.z = (byte) 9;
                                                objL = wu4Var.l(str3, b6jVar2);
                                                if (objL != jc3Var) {
                                                    b6jVar2.z = (byte) 10;
                                                    if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                        Integer num19 = new Integer(i);
                                                        Integer num110 = new Integer(i5);
                                                        b6jVar2.z = (byte) 11;
                                                        ja3Var2 = ja3Var;
                                                        str2 = str3;
                                                        z = true;
                                                        objM1 = leg.M0(b6jVar2, new hrg(str2, num19, num110, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                        if (objM1 != jc3Var) {
                                                            if (((Number) objM1).intValue() > 0) {
                                                                z2 = z;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            vh9 vh9Var19 = wh9.Companion;
                                                            b6jVar2.w = z2;
                                                            b6jVar2.z = (byte) 12;
                                                            utgVar = utgVar2;
                                                            if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                                vh9 vh9Var110 = wh9.Companion;
                                                                b6jVar2.w = z2;
                                                                b6jVar2.z = (byte) 13;
                                                                objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                                b6jVar = b6jVar2;
                                                                if (objH != jc3Var) {
                                                                    if (((Number) objH).intValue() > 0) {
                                                                        z3 = z;
                                                                    } else {
                                                                        z3 = false;
                                                                    }
                                                                    b6jVar.w = z2;
                                                                    b6jVar.x = z3;
                                                                    b6jVar.z = (byte) 14;
                                                                    z4 = z;
                                                                    int i16 = i;
                                                                    i3 = i16;
                                                                    i4 = i5;
                                                                    z5 = false;
                                                                    objM2 = leg.M0(b6jVar, new du4(str2, i16, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                    if (objM2 != jc3Var) {
                                                                        z6 = z2;
                                                                        z7 = z3;
                                                                        if (((Number) objM2).intValue() > 0) {
                                                                            z8 = z4;
                                                                        } else {
                                                                            z8 = z5;
                                                                        }
                                                                        if (z7) {
                                                                        }
                                                                        ja3 ja3Var12 = null;
                                                                        w6jVar = w6jVar2;
                                                                        z5j z5jVar19 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var12, (byte) 0);
                                                                        z5j z5jVar110 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var12, (byte) 1);
                                                                        b6jVar.w = z6;
                                                                        b6jVar.x = z7;
                                                                        b6jVar.y = z8;
                                                                        b6jVar.z = (byte) 15;
                                                                        objD = w6jVar.d(z5jVar19, z5jVar110, b6jVar);
                                                                        if (objD != jc3Var) {
                                                                            z9 = z6;
                                                                            String str13 = (String) objD;
                                                                            bugVar = w6jVar.h;
                                                                            wv0Var = w6jVar.a;
                                                                            vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str13, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                            b6jVar.w = z9;
                                                                            b6jVar.x = z7;
                                                                            b6jVar.y = z8;
                                                                            b6jVar.z = (byte) 16;
                                                                            if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                                return woiVar;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return jc3Var;
                }
                ja3Var = null;
                i2 = b6jVar2.H;
                if (i2 > 0) {
                    b6jVar2.z = (byte) 5;
                    if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                        b6jVar2.z = (byte) 6;
                        b6j b6jVar13 = b6jVar2;
                        objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar13, b6jVar13.B);
                        b6jVar2 = b6jVar13;
                        if (objY != jc3Var) {
                            b6jVar2.z = (byte) 7;
                            objK = wu4Var.k(i, b6jVar2, str3);
                            if (objK != jc3Var) {
                                b6jVar2.z = (byte) 8;
                                if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                    b6jVar2.z = (byte) 9;
                                    objL = wu4Var.l(str3, b6jVar2);
                                    if (objL != jc3Var) {
                                        b6jVar2.z = (byte) 10;
                                        if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                            Integer num111 = new Integer(i);
                                            Integer num112 = new Integer(i5);
                                            b6jVar2.z = (byte) 11;
                                            ja3Var2 = ja3Var;
                                            str2 = str3;
                                            z = true;
                                            objM1 = leg.M0(b6jVar2, new hrg(str2, num111, num112, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                            if (objM1 != jc3Var) {
                                                if (((Number) objM1).intValue() > 0) {
                                                    z2 = z;
                                                } else {
                                                    z2 = false;
                                                }
                                                vh9 vh9Var111 = wh9.Companion;
                                                b6jVar2.w = z2;
                                                b6jVar2.z = (byte) 12;
                                                utgVar = utgVar2;
                                                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                    vh9 vh9Var112 = wh9.Companion;
                                                    b6jVar2.w = z2;
                                                    b6jVar2.z = (byte) 13;
                                                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                    b6jVar = b6jVar2;
                                                    if (objH != jc3Var) {
                                                        if (((Number) objH).intValue() > 0) {
                                                            z3 = z;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        b6jVar.w = z2;
                                                        b6jVar.x = z3;
                                                        b6jVar.z = (byte) 14;
                                                        z4 = z;
                                                        int i17 = i;
                                                        i3 = i17;
                                                        i4 = i5;
                                                        z5 = false;
                                                        objM2 = leg.M0(b6jVar, new du4(str2, i17, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                        if (objM2 != jc3Var) {
                                                            z6 = z2;
                                                            z7 = z3;
                                                            if (((Number) objM2).intValue() > 0) {
                                                                z8 = z4;
                                                            } else {
                                                                z8 = z5;
                                                            }
                                                            if (z7) {
                                                            }
                                                            ja3 ja3Var13 = null;
                                                            w6jVar = w6jVar2;
                                                            z5j z5jVar111 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var13, (byte) 0);
                                                            z5j z5jVar112 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var13, (byte) 1);
                                                            b6jVar.w = z6;
                                                            b6jVar.x = z7;
                                                            b6jVar.y = z8;
                                                            b6jVar.z = (byte) 15;
                                                            objD = w6jVar.d(z5jVar111, z5jVar112, b6jVar);
                                                            if (objD != jc3Var) {
                                                                z9 = z6;
                                                                String str14 = (String) objD;
                                                                bugVar = w6jVar.h;
                                                                wv0Var = w6jVar.a;
                                                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str14, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                b6jVar.w = z9;
                                                                b6jVar.x = z7;
                                                                b6jVar.y = z8;
                                                                b6jVar.z = (byte) 16;
                                                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                    return woiVar;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    b6jVar2.z = (byte) 6;
                    b6j b6jVar14 = b6jVar2;
                    objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar14, b6jVar14.B);
                    b6jVar2 = b6jVar14;
                    if (objY != jc3Var) {
                        b6jVar2.z = (byte) 7;
                        objK = wu4Var.k(i, b6jVar2, str3);
                        if (objK != jc3Var) {
                            b6jVar2.z = (byte) 8;
                            if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                b6jVar2.z = (byte) 9;
                                objL = wu4Var.l(str3, b6jVar2);
                                if (objL != jc3Var) {
                                    b6jVar2.z = (byte) 10;
                                    if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                        Integer num113 = new Integer(i);
                                        Integer num114 = new Integer(i5);
                                        b6jVar2.z = (byte) 11;
                                        ja3Var2 = ja3Var;
                                        str2 = str3;
                                        z = true;
                                        objM1 = leg.M0(b6jVar2, new hrg(str2, num113, num114, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                        if (objM1 != jc3Var) {
                                            if (((Number) objM1).intValue() > 0) {
                                                z2 = z;
                                            } else {
                                                z2 = false;
                                            }
                                            vh9 vh9Var113 = wh9.Companion;
                                            b6jVar2.w = z2;
                                            b6jVar2.z = (byte) 12;
                                            utgVar = utgVar2;
                                            if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                vh9 vh9Var114 = wh9.Companion;
                                                b6jVar2.w = z2;
                                                b6jVar2.z = (byte) 13;
                                                objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                b6jVar = b6jVar2;
                                                if (objH != jc3Var) {
                                                    if (((Number) objH).intValue() > 0) {
                                                        z3 = z;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    b6jVar.w = z2;
                                                    b6jVar.x = z3;
                                                    b6jVar.z = (byte) 14;
                                                    z4 = z;
                                                    int i18 = i;
                                                    i3 = i18;
                                                    i4 = i5;
                                                    z5 = false;
                                                    objM2 = leg.M0(b6jVar, new du4(str2, i18, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                    if (objM2 != jc3Var) {
                                                        z6 = z2;
                                                        z7 = z3;
                                                        if (((Number) objM2).intValue() > 0) {
                                                            z8 = z4;
                                                        } else {
                                                            z8 = z5;
                                                        }
                                                        if (z7) {
                                                        }
                                                        ja3 ja3Var14 = null;
                                                        w6jVar = w6jVar2;
                                                        z5j z5jVar113 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var14, (byte) 0);
                                                        z5j z5jVar114 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var14, (byte) 1);
                                                        b6jVar.w = z6;
                                                        b6jVar.x = z7;
                                                        b6jVar.y = z8;
                                                        b6jVar.z = (byte) 15;
                                                        objD = w6jVar.d(z5jVar113, z5jVar114, b6jVar);
                                                        if (objD != jc3Var) {
                                                            z9 = z6;
                                                            String str15 = (String) objD;
                                                            bugVar = w6jVar.h;
                                                            wv0Var = w6jVar.a;
                                                            vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str15, null, null, null, 0L, null, null, null, null, false, 262017);
                                                            b6jVar.w = z9;
                                                            b6jVar.x = z7;
                                                            b6jVar.y = z8;
                                                            b6jVar.z = (byte) 16;
                                                            if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                return woiVar;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                d26.N(obj);
                i = i6;
                str3 = str3;
                w6jVar2 = w6jVar2;
                jc3Var = jc3Var2;
                if (i == 0) {
                    b6jVar2.z = (byte) 3;
                    ja3Var = null;
                    objM0 = leg.M0(b6jVar2, new rbc(str3, ja3Var, (byte) 27), ateVar.a, false, true);
                    if (objM0 != jc3Var) {
                        objM0 = woiVar;
                    }
                    if (objM0 != jc3Var) {
                        i2 = b6jVar2.H;
                        if (i2 > 0) {
                            b6jVar2.z = (byte) 5;
                            if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                                b6jVar2.z = (byte) 6;
                                b6j b6jVar15 = b6jVar2;
                                objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar15, b6jVar15.B);
                                b6jVar2 = b6jVar15;
                                if (objY != jc3Var) {
                                    b6jVar2.z = (byte) 7;
                                    objK = wu4Var.k(i, b6jVar2, str3);
                                    if (objK != jc3Var) {
                                        b6jVar2.z = (byte) 8;
                                        if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                            b6jVar2.z = (byte) 9;
                                            objL = wu4Var.l(str3, b6jVar2);
                                            if (objL != jc3Var) {
                                                b6jVar2.z = (byte) 10;
                                                if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                    Integer num115 = new Integer(i);
                                                    Integer num116 = new Integer(i5);
                                                    b6jVar2.z = (byte) 11;
                                                    ja3Var2 = ja3Var;
                                                    str2 = str3;
                                                    z = true;
                                                    objM1 = leg.M0(b6jVar2, new hrg(str2, num115, num116, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                    if (objM1 != jc3Var) {
                                                        if (((Number) objM1).intValue() > 0) {
                                                            z2 = z;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        vh9 vh9Var115 = wh9.Companion;
                                                        b6jVar2.w = z2;
                                                        b6jVar2.z = (byte) 12;
                                                        utgVar = utgVar2;
                                                        if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                            vh9 vh9Var116 = wh9.Companion;
                                                            b6jVar2.w = z2;
                                                            b6jVar2.z = (byte) 13;
                                                            objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                            b6jVar = b6jVar2;
                                                            if (objH != jc3Var) {
                                                                if (((Number) objH).intValue() > 0) {
                                                                    z3 = z;
                                                                } else {
                                                                    z3 = false;
                                                                }
                                                                b6jVar.w = z2;
                                                                b6jVar.x = z3;
                                                                b6jVar.z = (byte) 14;
                                                                z4 = z;
                                                                int i19 = i;
                                                                i3 = i19;
                                                                i4 = i5;
                                                                z5 = false;
                                                                objM2 = leg.M0(b6jVar, new du4(str2, i19, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                if (objM2 != jc3Var) {
                                                                    z6 = z2;
                                                                    z7 = z3;
                                                                    if (((Number) objM2).intValue() > 0) {
                                                                        z8 = z4;
                                                                    } else {
                                                                        z8 = z5;
                                                                    }
                                                                    if (z7) {
                                                                    }
                                                                    ja3 ja3Var15 = null;
                                                                    w6jVar = w6jVar2;
                                                                    z5j z5jVar115 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var15, (byte) 0);
                                                                    z5j z5jVar116 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var15, (byte) 1);
                                                                    b6jVar.w = z6;
                                                                    b6jVar.x = z7;
                                                                    b6jVar.y = z8;
                                                                    b6jVar.z = (byte) 15;
                                                                    objD = w6jVar.d(z5jVar115, z5jVar116, b6jVar);
                                                                    if (objD != jc3Var) {
                                                                        z9 = z6;
                                                                        String str16 = (String) objD;
                                                                        bugVar = w6jVar.h;
                                                                        wv0Var = w6jVar.a;
                                                                        vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str16, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                        b6jVar.w = z9;
                                                                        b6jVar.x = z7;
                                                                        b6jVar.y = z8;
                                                                        b6jVar.z = (byte) 16;
                                                                        if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                            return woiVar;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            b6jVar2.z = (byte) 6;
                            b6j b6jVar16 = b6jVar2;
                            objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar16, b6jVar16.B);
                            b6jVar2 = b6jVar16;
                            if (objY != jc3Var) {
                                b6jVar2.z = (byte) 7;
                                objK = wu4Var.k(i, b6jVar2, str3);
                                if (objK != jc3Var) {
                                    b6jVar2.z = (byte) 8;
                                    if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                        b6jVar2.z = (byte) 9;
                                        objL = wu4Var.l(str3, b6jVar2);
                                        if (objL != jc3Var) {
                                            b6jVar2.z = (byte) 10;
                                            if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                Integer num117 = new Integer(i);
                                                Integer num118 = new Integer(i5);
                                                b6jVar2.z = (byte) 11;
                                                ja3Var2 = ja3Var;
                                                str2 = str3;
                                                z = true;
                                                objM1 = leg.M0(b6jVar2, new hrg(str2, num117, num118, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                if (objM1 != jc3Var) {
                                                    if (((Number) objM1).intValue() > 0) {
                                                        z2 = z;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    vh9 vh9Var117 = wh9.Companion;
                                                    b6jVar2.w = z2;
                                                    b6jVar2.z = (byte) 12;
                                                    utgVar = utgVar2;
                                                    if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                        vh9 vh9Var118 = wh9.Companion;
                                                        b6jVar2.w = z2;
                                                        b6jVar2.z = (byte) 13;
                                                        objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                        b6jVar = b6jVar2;
                                                        if (objH != jc3Var) {
                                                            if (((Number) objH).intValue() > 0) {
                                                                z3 = z;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            b6jVar.w = z2;
                                                            b6jVar.x = z3;
                                                            b6jVar.z = (byte) 14;
                                                            z4 = z;
                                                            int i110 = i;
                                                            i3 = i110;
                                                            i4 = i5;
                                                            z5 = false;
                                                            objM2 = leg.M0(b6jVar, new du4(str2, i110, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                            if (objM2 != jc3Var) {
                                                                z6 = z2;
                                                                z7 = z3;
                                                                if (((Number) objM2).intValue() > 0) {
                                                                    z8 = z4;
                                                                } else {
                                                                    z8 = z5;
                                                                }
                                                                if (z7) {
                                                                }
                                                                ja3 ja3Var16 = null;
                                                                w6jVar = w6jVar2;
                                                                z5j z5jVar117 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var16, (byte) 0);
                                                                z5j z5jVar118 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var16, (byte) 1);
                                                                b6jVar.w = z6;
                                                                b6jVar.x = z7;
                                                                b6jVar.y = z8;
                                                                b6jVar.z = (byte) 15;
                                                                objD = w6jVar.d(z5jVar117, z5jVar118, b6jVar);
                                                                if (objD != jc3Var) {
                                                                    z9 = z6;
                                                                    String str17 = (String) objD;
                                                                    bugVar = w6jVar.h;
                                                                    wv0Var = w6jVar.a;
                                                                    vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str17, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                    b6jVar.w = z9;
                                                                    b6jVar.x = z7;
                                                                    b6jVar.y = z8;
                                                                    b6jVar.z = (byte) 16;
                                                                    if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                        return woiVar;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ja3Var = null;
                    b6jVar2.z = (byte) 4;
                    if (ateVar.e(str3, b6jVar2) != jc3Var) {
                        i2 = b6jVar2.H;
                        if (i2 > 0) {
                            b6jVar2.z = (byte) 5;
                            if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                                b6jVar2.z = (byte) 6;
                                b6j b6jVar17 = b6jVar2;
                                objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar17, b6jVar17.B);
                                b6jVar2 = b6jVar17;
                                if (objY != jc3Var) {
                                    b6jVar2.z = (byte) 7;
                                    objK = wu4Var.k(i, b6jVar2, str3);
                                    if (objK != jc3Var) {
                                        b6jVar2.z = (byte) 8;
                                        if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                            b6jVar2.z = (byte) 9;
                                            objL = wu4Var.l(str3, b6jVar2);
                                            if (objL != jc3Var) {
                                                b6jVar2.z = (byte) 10;
                                                if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                    Integer num119 = new Integer(i);
                                                    Integer num1110 = new Integer(i5);
                                                    b6jVar2.z = (byte) 11;
                                                    ja3Var2 = ja3Var;
                                                    str2 = str3;
                                                    z = true;
                                                    objM1 = leg.M0(b6jVar2, new hrg(str2, num119, num1110, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                    if (objM1 != jc3Var) {
                                                        if (((Number) objM1).intValue() > 0) {
                                                            z2 = z;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        vh9 vh9Var119 = wh9.Companion;
                                                        b6jVar2.w = z2;
                                                        b6jVar2.z = (byte) 12;
                                                        utgVar = utgVar2;
                                                        if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                            vh9 vh9Var1110 = wh9.Companion;
                                                            b6jVar2.w = z2;
                                                            b6jVar2.z = (byte) 13;
                                                            objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                            b6jVar = b6jVar2;
                                                            if (objH != jc3Var) {
                                                                if (((Number) objH).intValue() > 0) {
                                                                    z3 = z;
                                                                } else {
                                                                    z3 = false;
                                                                }
                                                                b6jVar.w = z2;
                                                                b6jVar.x = z3;
                                                                b6jVar.z = (byte) 14;
                                                                z4 = z;
                                                                int i111 = i;
                                                                i3 = i111;
                                                                i4 = i5;
                                                                z5 = false;
                                                                objM2 = leg.M0(b6jVar, new du4(str2, i111, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                                if (objM2 != jc3Var) {
                                                                    z6 = z2;
                                                                    z7 = z3;
                                                                    if (((Number) objM2).intValue() > 0) {
                                                                        z8 = z4;
                                                                    } else {
                                                                        z8 = z5;
                                                                    }
                                                                    if (z7) {
                                                                    }
                                                                    ja3 ja3Var17 = null;
                                                                    w6jVar = w6jVar2;
                                                                    z5j z5jVar119 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var17, (byte) 0);
                                                                    z5j z5jVar1110 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var17, (byte) 1);
                                                                    b6jVar.w = z6;
                                                                    b6jVar.x = z7;
                                                                    b6jVar.y = z8;
                                                                    b6jVar.z = (byte) 15;
                                                                    objD = w6jVar.d(z5jVar119, z5jVar1110, b6jVar);
                                                                    if (objD != jc3Var) {
                                                                        z9 = z6;
                                                                        String str18 = (String) objD;
                                                                        bugVar = w6jVar.h;
                                                                        wv0Var = w6jVar.a;
                                                                        vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str18, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                        b6jVar.w = z9;
                                                                        b6jVar.x = z7;
                                                                        b6jVar.y = z8;
                                                                        b6jVar.z = (byte) 16;
                                                                        if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                            return woiVar;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            b6jVar2.z = (byte) 6;
                            b6j b6jVar18 = b6jVar2;
                            objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar18, b6jVar18.B);
                            b6jVar2 = b6jVar18;
                            if (objY != jc3Var) {
                                b6jVar2.z = (byte) 7;
                                objK = wu4Var.k(i, b6jVar2, str3);
                                if (objK != jc3Var) {
                                    b6jVar2.z = (byte) 8;
                                    if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                        b6jVar2.z = (byte) 9;
                                        objL = wu4Var.l(str3, b6jVar2);
                                        if (objL != jc3Var) {
                                            b6jVar2.z = (byte) 10;
                                            if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                                Integer num1111 = new Integer(i);
                                                Integer num1112 = new Integer(i5);
                                                b6jVar2.z = (byte) 11;
                                                ja3Var2 = ja3Var;
                                                str2 = str3;
                                                z = true;
                                                objM1 = leg.M0(b6jVar2, new hrg(str2, num1111, num1112, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                                if (objM1 != jc3Var) {
                                                    if (((Number) objM1).intValue() > 0) {
                                                        z2 = z;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    vh9 vh9Var1111 = wh9.Companion;
                                                    b6jVar2.w = z2;
                                                    b6jVar2.z = (byte) 12;
                                                    utgVar = utgVar2;
                                                    if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                        vh9 vh9Var1112 = wh9.Companion;
                                                        b6jVar2.w = z2;
                                                        b6jVar2.z = (byte) 13;
                                                        objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                        b6jVar = b6jVar2;
                                                        if (objH != jc3Var) {
                                                            if (((Number) objH).intValue() > 0) {
                                                                z3 = z;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            b6jVar.w = z2;
                                                            b6jVar.x = z3;
                                                            b6jVar.z = (byte) 14;
                                                            z4 = z;
                                                            int i112 = i;
                                                            i3 = i112;
                                                            i4 = i5;
                                                            z5 = false;
                                                            objM2 = leg.M0(b6jVar, new du4(str2, i112, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                            if (objM2 != jc3Var) {
                                                                z6 = z2;
                                                                z7 = z3;
                                                                if (((Number) objM2).intValue() > 0) {
                                                                    z8 = z4;
                                                                } else {
                                                                    z8 = z5;
                                                                }
                                                                if (z7) {
                                                                }
                                                                ja3 ja3Var18 = null;
                                                                w6jVar = w6jVar2;
                                                                z5j z5jVar1111 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var18, (byte) 0);
                                                                z5j z5jVar1112 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var18, (byte) 1);
                                                                b6jVar.w = z6;
                                                                b6jVar.x = z7;
                                                                b6jVar.y = z8;
                                                                b6jVar.z = (byte) 15;
                                                                objD = w6jVar.d(z5jVar1111, z5jVar1112, b6jVar);
                                                                if (objD != jc3Var) {
                                                                    z9 = z6;
                                                                    String str19 = (String) objD;
                                                                    bugVar = w6jVar.h;
                                                                    wv0Var = w6jVar.a;
                                                                    vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str19, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                    b6jVar.w = z9;
                                                                    b6jVar.x = z7;
                                                                    b6jVar.y = z8;
                                                                    b6jVar.z = (byte) 16;
                                                                    if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                        return woiVar;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
            case 4:
                d26.N(obj);
                i = i6;
                str3 = str3;
                w6jVar2 = w6jVar2;
                ja3Var = null;
                jc3Var = jc3Var2;
                i2 = b6jVar2.H;
                if (i2 > 0) {
                    b6jVar2.z = (byte) 5;
                    if (ateVar.f(i2, b6jVar2, str3) != jc3Var) {
                        b6jVar2.z = (byte) 6;
                        b6j b6jVar19 = b6jVar2;
                        objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar19, b6jVar19.B);
                        b6jVar2 = b6jVar19;
                        if (objY != jc3Var) {
                            b6jVar2.z = (byte) 7;
                            objK = wu4Var.k(i, b6jVar2, str3);
                            if (objK != jc3Var) {
                                b6jVar2.z = (byte) 8;
                                if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                    b6jVar2.z = (byte) 9;
                                    objL = wu4Var.l(str3, b6jVar2);
                                    if (objL != jc3Var) {
                                        b6jVar2.z = (byte) 10;
                                        if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                            Integer num1113 = new Integer(i);
                                            Integer num1114 = new Integer(i5);
                                            b6jVar2.z = (byte) 11;
                                            ja3Var2 = ja3Var;
                                            str2 = str3;
                                            z = true;
                                            objM1 = leg.M0(b6jVar2, new hrg(str2, num1113, num1114, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                            if (objM1 != jc3Var) {
                                                if (((Number) objM1).intValue() > 0) {
                                                    z2 = z;
                                                } else {
                                                    z2 = false;
                                                }
                                                vh9 vh9Var1113 = wh9.Companion;
                                                b6jVar2.w = z2;
                                                b6jVar2.z = (byte) 12;
                                                utgVar = utgVar2;
                                                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                    vh9 vh9Var1114 = wh9.Companion;
                                                    b6jVar2.w = z2;
                                                    b6jVar2.z = (byte) 13;
                                                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                    b6jVar = b6jVar2;
                                                    if (objH != jc3Var) {
                                                        if (((Number) objH).intValue() > 0) {
                                                            z3 = z;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        b6jVar.w = z2;
                                                        b6jVar.x = z3;
                                                        b6jVar.z = (byte) 14;
                                                        z4 = z;
                                                        int i113 = i;
                                                        i3 = i113;
                                                        i4 = i5;
                                                        z5 = false;
                                                        objM2 = leg.M0(b6jVar, new du4(str2, i113, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                        if (objM2 != jc3Var) {
                                                            z6 = z2;
                                                            z7 = z3;
                                                            if (((Number) objM2).intValue() > 0) {
                                                                z8 = z4;
                                                            } else {
                                                                z8 = z5;
                                                            }
                                                            if (z7) {
                                                            }
                                                            ja3 ja3Var19 = null;
                                                            w6jVar = w6jVar2;
                                                            z5j z5jVar1113 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var19, (byte) 0);
                                                            z5j z5jVar1114 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var19, (byte) 1);
                                                            b6jVar.w = z6;
                                                            b6jVar.x = z7;
                                                            b6jVar.y = z8;
                                                            b6jVar.z = (byte) 15;
                                                            objD = w6jVar.d(z5jVar1113, z5jVar1114, b6jVar);
                                                            if (objD != jc3Var) {
                                                                z9 = z6;
                                                                String str110 = (String) objD;
                                                                bugVar = w6jVar.h;
                                                                wv0Var = w6jVar.a;
                                                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str110, null, null, null, 0L, null, null, null, null, false, 262017);
                                                                b6jVar.w = z9;
                                                                b6jVar.x = z7;
                                                                b6jVar.y = z8;
                                                                b6jVar.z = (byte) 16;
                                                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                    return woiVar;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    b6jVar2.z = (byte) 6;
                    b6j b6jVar110 = b6jVar2;
                    objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar110, b6jVar110.B);
                    b6jVar2 = b6jVar110;
                    if (objY != jc3Var) {
                        b6jVar2.z = (byte) 7;
                        objK = wu4Var.k(i, b6jVar2, str3);
                        if (objK != jc3Var) {
                            b6jVar2.z = (byte) 8;
                            if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                                b6jVar2.z = (byte) 9;
                                objL = wu4Var.l(str3, b6jVar2);
                                if (objL != jc3Var) {
                                    b6jVar2.z = (byte) 10;
                                    if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                        Integer num1115 = new Integer(i);
                                        Integer num1116 = new Integer(i5);
                                        b6jVar2.z = (byte) 11;
                                        ja3Var2 = ja3Var;
                                        str2 = str3;
                                        z = true;
                                        objM1 = leg.M0(b6jVar2, new hrg(str2, num1115, num1116, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                        if (objM1 != jc3Var) {
                                            if (((Number) objM1).intValue() > 0) {
                                                z2 = z;
                                            } else {
                                                z2 = false;
                                            }
                                            vh9 vh9Var1115 = wh9.Companion;
                                            b6jVar2.w = z2;
                                            b6jVar2.z = (byte) 12;
                                            utgVar = utgVar2;
                                            if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                                vh9 vh9Var1116 = wh9.Companion;
                                                b6jVar2.w = z2;
                                                b6jVar2.z = (byte) 13;
                                                objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                                b6jVar = b6jVar2;
                                                if (objH != jc3Var) {
                                                    if (((Number) objH).intValue() > 0) {
                                                        z3 = z;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    b6jVar.w = z2;
                                                    b6jVar.x = z3;
                                                    b6jVar.z = (byte) 14;
                                                    z4 = z;
                                                    int i114 = i;
                                                    i3 = i114;
                                                    i4 = i5;
                                                    z5 = false;
                                                    objM2 = leg.M0(b6jVar, new du4(str2, i114, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                    if (objM2 != jc3Var) {
                                                        z6 = z2;
                                                        z7 = z3;
                                                        if (((Number) objM2).intValue() > 0) {
                                                            z8 = z4;
                                                        } else {
                                                            z8 = z5;
                                                        }
                                                        if (z7) {
                                                        }
                                                        ja3 ja3Var110 = null;
                                                        w6jVar = w6jVar2;
                                                        z5j z5jVar1115 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var110, (byte) 0);
                                                        z5j z5jVar1116 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var110, (byte) 1);
                                                        b6jVar.w = z6;
                                                        b6jVar.x = z7;
                                                        b6jVar.y = z8;
                                                        b6jVar.z = (byte) 15;
                                                        objD = w6jVar.d(z5jVar1115, z5jVar1116, b6jVar);
                                                        if (objD != jc3Var) {
                                                            z9 = z6;
                                                            String str111 = (String) objD;
                                                            bugVar = w6jVar.h;
                                                            wv0Var = w6jVar.a;
                                                            vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str111, null, null, null, 0L, null, null, null, null, false, 262017);
                                                            b6jVar.w = z9;
                                                            b6jVar.x = z7;
                                                            b6jVar.y = z8;
                                                            b6jVar.z = (byte) 16;
                                                            if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                                return woiVar;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 5:
                d26.N(obj);
                i = i6;
                str3 = str3;
                w6jVar2 = w6jVar2;
                ja3Var = null;
                jc3Var = jc3Var2;
                b6jVar2.z = (byte) 6;
                b6j b6jVar111 = b6jVar2;
                objY = wu4Var.y(b6jVar2.C, b6jVar2.D, 0, b6jVar111, b6jVar111.B);
                b6jVar2 = b6jVar111;
                if (objY != jc3Var) {
                    b6jVar2.z = (byte) 7;
                    objK = wu4Var.k(i, b6jVar2, str3);
                    if (objK != jc3Var) {
                        b6jVar2.z = (byte) 8;
                        if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                            b6jVar2.z = (byte) 9;
                            objL = wu4Var.l(str3, b6jVar2);
                            if (objL != jc3Var) {
                                b6jVar2.z = (byte) 10;
                                if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                    Integer num1117 = new Integer(i);
                                    Integer num1118 = new Integer(i5);
                                    b6jVar2.z = (byte) 11;
                                    ja3Var2 = ja3Var;
                                    str2 = str3;
                                    z = true;
                                    objM1 = leg.M0(b6jVar2, new hrg(str2, num1117, num1118, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                    if (objM1 != jc3Var) {
                                        if (((Number) objM1).intValue() > 0) {
                                            z2 = z;
                                        } else {
                                            z2 = false;
                                        }
                                        vh9 vh9Var1117 = wh9.Companion;
                                        b6jVar2.w = z2;
                                        b6jVar2.z = (byte) 12;
                                        utgVar = utgVar2;
                                        if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                            vh9 vh9Var1118 = wh9.Companion;
                                            b6jVar2.w = z2;
                                            b6jVar2.z = (byte) 13;
                                            objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                            b6jVar = b6jVar2;
                                            if (objH != jc3Var) {
                                                if (((Number) objH).intValue() > 0) {
                                                    z3 = z;
                                                } else {
                                                    z3 = false;
                                                }
                                                b6jVar.w = z2;
                                                b6jVar.x = z3;
                                                b6jVar.z = (byte) 14;
                                                z4 = z;
                                                int i115 = i;
                                                i3 = i115;
                                                i4 = i5;
                                                z5 = false;
                                                objM2 = leg.M0(b6jVar, new du4(str2, i115, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                                if (objM2 != jc3Var) {
                                                    z6 = z2;
                                                    z7 = z3;
                                                    if (((Number) objM2).intValue() > 0) {
                                                        z8 = z4;
                                                    } else {
                                                        z8 = z5;
                                                    }
                                                    if (z7) {
                                                    }
                                                    ja3 ja3Var111 = null;
                                                    w6jVar = w6jVar2;
                                                    z5j z5jVar1117 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var111, (byte) 0);
                                                    z5j z5jVar1118 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var111, (byte) 1);
                                                    b6jVar.w = z6;
                                                    b6jVar.x = z7;
                                                    b6jVar.y = z8;
                                                    b6jVar.z = (byte) 15;
                                                    objD = w6jVar.d(z5jVar1117, z5jVar1118, b6jVar);
                                                    if (objD != jc3Var) {
                                                        z9 = z6;
                                                        String str112 = (String) objD;
                                                        bugVar = w6jVar.h;
                                                        wv0Var = w6jVar.a;
                                                        vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str112, null, null, null, 0L, null, null, null, null, false, 262017);
                                                        b6jVar.w = z9;
                                                        b6jVar.x = z7;
                                                        b6jVar.y = z8;
                                                        b6jVar.z = (byte) 16;
                                                        if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                            return woiVar;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 6:
                d26.N(obj);
                i = i6;
                str3 = str3;
                w6jVar2 = w6jVar2;
                ja3Var = null;
                jc3Var = jc3Var2;
                b6jVar2.z = (byte) 7;
                objK = wu4Var.k(i, b6jVar2, str3);
                if (objK != jc3Var) {
                    b6jVar2.z = (byte) 8;
                    if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                        b6jVar2.z = (byte) 9;
                        objL = wu4Var.l(str3, b6jVar2);
                        if (objL != jc3Var) {
                            b6jVar2.z = (byte) 10;
                            if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                                Integer num1119 = new Integer(i);
                                Integer num11110 = new Integer(i5);
                                b6jVar2.z = (byte) 11;
                                ja3Var2 = ja3Var;
                                str2 = str3;
                                z = true;
                                objM1 = leg.M0(b6jVar2, new hrg(str2, num1119, num11110, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                                if (objM1 != jc3Var) {
                                    if (((Number) objM1).intValue() > 0) {
                                        z2 = z;
                                    } else {
                                        z2 = false;
                                    }
                                    vh9 vh9Var1119 = wh9.Companion;
                                    b6jVar2.w = z2;
                                    b6jVar2.z = (byte) 12;
                                    utgVar = utgVar2;
                                    if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                        vh9 vh9Var11110 = wh9.Companion;
                                        b6jVar2.w = z2;
                                        b6jVar2.z = (byte) 13;
                                        objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                        b6jVar = b6jVar2;
                                        if (objH != jc3Var) {
                                            if (((Number) objH).intValue() > 0) {
                                                z3 = z;
                                            } else {
                                                z3 = false;
                                            }
                                            b6jVar.w = z2;
                                            b6jVar.x = z3;
                                            b6jVar.z = (byte) 14;
                                            z4 = z;
                                            int i116 = i;
                                            i3 = i116;
                                            i4 = i5;
                                            z5 = false;
                                            objM2 = leg.M0(b6jVar, new du4(str2, i116, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                            if (objM2 != jc3Var) {
                                                z6 = z2;
                                                z7 = z3;
                                                if (((Number) objM2).intValue() > 0) {
                                                    z8 = z4;
                                                } else {
                                                    z8 = z5;
                                                }
                                                if (z7) {
                                                }
                                                ja3 ja3Var112 = null;
                                                w6jVar = w6jVar2;
                                                z5j z5jVar1119 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var112, (byte) 0);
                                                z5j z5jVar11110 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var112, (byte) 1);
                                                b6jVar.w = z6;
                                                b6jVar.x = z7;
                                                b6jVar.y = z8;
                                                b6jVar.z = (byte) 15;
                                                objD = w6jVar.d(z5jVar1119, z5jVar11110, b6jVar);
                                                if (objD != jc3Var) {
                                                    z9 = z6;
                                                    String str113 = (String) objD;
                                                    bugVar = w6jVar.h;
                                                    wv0Var = w6jVar.a;
                                                    vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str113, null, null, null, 0L, null, null, null, null, false, 262017);
                                                    b6jVar.w = z9;
                                                    b6jVar.x = z7;
                                                    b6jVar.y = z8;
                                                    b6jVar.z = (byte) 16;
                                                    if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                        return woiVar;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 7:
                d26.N(obj);
                objK = obj;
                i = i6;
                str3 = str3;
                w6jVar2 = w6jVar2;
                ja3Var = null;
                jc3Var = jc3Var2;
                b6jVar2.z = (byte) 8;
                if (rudVar.s(i, b6jVar2, str3, (String) objK) != jc3Var) {
                    b6jVar2.z = (byte) 9;
                    objL = wu4Var.l(str3, b6jVar2);
                    if (objL != jc3Var) {
                        b6jVar2.z = (byte) 10;
                        if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                            Integer num11111 = new Integer(i);
                            Integer num11112 = new Integer(i5);
                            b6jVar2.z = (byte) 11;
                            ja3Var2 = ja3Var;
                            str2 = str3;
                            z = true;
                            objM1 = leg.M0(b6jVar2, new hrg(str2, num11111, num11112, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                            if (objM1 != jc3Var) {
                                if (((Number) objM1).intValue() > 0) {
                                    z2 = z;
                                } else {
                                    z2 = false;
                                }
                                vh9 vh9Var11111 = wh9.Companion;
                                b6jVar2.w = z2;
                                b6jVar2.z = (byte) 12;
                                utgVar = utgVar2;
                                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                    vh9 vh9Var11112 = wh9.Companion;
                                    b6jVar2.w = z2;
                                    b6jVar2.z = (byte) 13;
                                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                    b6jVar = b6jVar2;
                                    if (objH != jc3Var) {
                                        if (((Number) objH).intValue() > 0) {
                                            z3 = z;
                                        } else {
                                            z3 = false;
                                        }
                                        b6jVar.w = z2;
                                        b6jVar.x = z3;
                                        b6jVar.z = (byte) 14;
                                        z4 = z;
                                        int i117 = i;
                                        i3 = i117;
                                        i4 = i5;
                                        z5 = false;
                                        objM2 = leg.M0(b6jVar, new du4(str2, i117, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                        if (objM2 != jc3Var) {
                                            z6 = z2;
                                            z7 = z3;
                                            if (((Number) objM2).intValue() > 0) {
                                                z8 = z4;
                                            } else {
                                                z8 = z5;
                                            }
                                            if (z7) {
                                            }
                                            ja3 ja3Var113 = null;
                                            w6jVar = w6jVar2;
                                            z5j z5jVar11111 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var113, (byte) 0);
                                            z5j z5jVar11112 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var113, (byte) 1);
                                            b6jVar.w = z6;
                                            b6jVar.x = z7;
                                            b6jVar.y = z8;
                                            b6jVar.z = (byte) 15;
                                            objD = w6jVar.d(z5jVar11111, z5jVar11112, b6jVar);
                                            if (objD != jc3Var) {
                                                z9 = z6;
                                                String str114 = (String) objD;
                                                bugVar = w6jVar.h;
                                                wv0Var = w6jVar.a;
                                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str114, null, null, null, 0L, null, null, null, null, false, 262017);
                                                b6jVar.w = z9;
                                                b6jVar.x = z7;
                                                b6jVar.y = z8;
                                                b6jVar.z = (byte) 16;
                                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                    return woiVar;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 8:
                d26.N(obj);
                i = i6;
                str3 = str3;
                w6jVar2 = w6jVar2;
                ja3Var = null;
                jc3Var = jc3Var2;
                b6jVar2.z = (byte) 9;
                objL = wu4Var.l(str3, b6jVar2);
                if (objL != jc3Var) {
                    b6jVar2.z = (byte) 10;
                    if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                        Integer num11113 = new Integer(i);
                        Integer num11114 = new Integer(i5);
                        b6jVar2.z = (byte) 11;
                        ja3Var2 = ja3Var;
                        str2 = str3;
                        z = true;
                        objM1 = leg.M0(b6jVar2, new hrg(str2, num11113, num11114, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                        if (objM1 != jc3Var) {
                            if (((Number) objM1).intValue() > 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            vh9 vh9Var11113 = wh9.Companion;
                            b6jVar2.w = z2;
                            b6jVar2.z = (byte) 12;
                            utgVar = utgVar2;
                            if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                                vh9 vh9Var11114 = wh9.Companion;
                                b6jVar2.w = z2;
                                b6jVar2.z = (byte) 13;
                                objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                                b6jVar = b6jVar2;
                                if (objH != jc3Var) {
                                    if (((Number) objH).intValue() > 0) {
                                        z3 = z;
                                    } else {
                                        z3 = false;
                                    }
                                    b6jVar.w = z2;
                                    b6jVar.x = z3;
                                    b6jVar.z = (byte) 14;
                                    z4 = z;
                                    int i118 = i;
                                    i3 = i118;
                                    i4 = i5;
                                    z5 = false;
                                    objM2 = leg.M0(b6jVar, new du4(str2, i118, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                    if (objM2 != jc3Var) {
                                        z6 = z2;
                                        z7 = z3;
                                        if (((Number) objM2).intValue() > 0) {
                                            z8 = z4;
                                        } else {
                                            z8 = z5;
                                        }
                                        if (z7) {
                                        }
                                        ja3 ja3Var114 = null;
                                        w6jVar = w6jVar2;
                                        z5j z5jVar11113 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var114, (byte) 0);
                                        z5j z5jVar11114 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var114, (byte) 1);
                                        b6jVar.w = z6;
                                        b6jVar.x = z7;
                                        b6jVar.y = z8;
                                        b6jVar.z = (byte) 15;
                                        objD = w6jVar.d(z5jVar11113, z5jVar11114, b6jVar);
                                        if (objD != jc3Var) {
                                            z9 = z6;
                                            String str115 = (String) objD;
                                            bugVar = w6jVar.h;
                                            wv0Var = w6jVar.a;
                                            vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str115, null, null, null, 0L, null, null, null, null, false, 262017);
                                            b6jVar.w = z9;
                                            b6jVar.x = z7;
                                            b6jVar.y = z8;
                                            b6jVar.z = (byte) 16;
                                            if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 9:
                d26.N(obj);
                objL = obj;
                i = i6;
                str3 = str3;
                w6jVar2 = w6jVar2;
                ja3Var = null;
                jc3Var = jc3Var2;
                b6jVar2.z = (byte) 10;
                if (ateVar.P(str3, (String) objL, b6jVar2) != jc3Var) {
                    Integer num11115 = new Integer(i);
                    Integer num11116 = new Integer(i5);
                    b6jVar2.z = (byte) 11;
                    ja3Var2 = ja3Var;
                    str2 = str3;
                    z = true;
                    objM1 = leg.M0(b6jVar2, new hrg(str2, num11115, num11116, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                    if (objM1 != jc3Var) {
                        if (((Number) objM1).intValue() > 0) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        vh9 vh9Var11115 = wh9.Companion;
                        b6jVar2.w = z2;
                        b6jVar2.z = (byte) 12;
                        utgVar = utgVar2;
                        if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                            vh9 vh9Var11116 = wh9.Companion;
                            b6jVar2.w = z2;
                            b6jVar2.z = (byte) 13;
                            objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                            b6jVar = b6jVar2;
                            if (objH != jc3Var) {
                                if (((Number) objH).intValue() > 0) {
                                    z3 = z;
                                } else {
                                    z3 = false;
                                }
                                b6jVar.w = z2;
                                b6jVar.x = z3;
                                b6jVar.z = (byte) 14;
                                z4 = z;
                                int i119 = i;
                                i3 = i119;
                                i4 = i5;
                                z5 = false;
                                objM2 = leg.M0(b6jVar, new du4(str2, i119, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                                if (objM2 != jc3Var) {
                                    z6 = z2;
                                    z7 = z3;
                                    if (((Number) objM2).intValue() > 0) {
                                        z8 = z4;
                                    } else {
                                        z8 = z5;
                                    }
                                    if (z7) {
                                    }
                                    ja3 ja3Var115 = null;
                                    w6jVar = w6jVar2;
                                    z5j z5jVar11115 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var115, (byte) 0);
                                    z5j z5jVar11116 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var115, (byte) 1);
                                    b6jVar.w = z6;
                                    b6jVar.x = z7;
                                    b6jVar.y = z8;
                                    b6jVar.z = (byte) 15;
                                    objD = w6jVar.d(z5jVar11115, z5jVar11116, b6jVar);
                                    if (objD != jc3Var) {
                                        z9 = z6;
                                        String str116 = (String) objD;
                                        bugVar = w6jVar.h;
                                        wv0Var = w6jVar.a;
                                        vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str116, null, null, null, 0L, null, null, null, null, false, 262017);
                                        b6jVar.w = z9;
                                        b6jVar.x = z7;
                                        b6jVar.y = z8;
                                        b6jVar.z = (byte) 16;
                                        if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                            return woiVar;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 10:
                d26.N(obj);
                i = i6;
                str3 = str3;
                w6jVar2 = w6jVar2;
                ja3Var = null;
                jc3Var = jc3Var2;
                Integer num11117 = new Integer(i);
                Integer num11118 = new Integer(i5);
                b6jVar2.z = (byte) 11;
                ja3Var2 = ja3Var;
                str2 = str3;
                z = true;
                objM1 = leg.M0(b6jVar2, new hrg(str2, num11117, num11118, ja3Var2, (byte) 2), v2jVar.c.a, true, false);
                if (objM1 != jc3Var) {
                    if (((Number) objM1).intValue() > 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    vh9 vh9Var11117 = wh9.Companion;
                    b6jVar2.w = z2;
                    b6jVar2.z = (byte) 12;
                    utgVar = utgVar2;
                    if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                        vh9 vh9Var11118 = wh9.Companion;
                        b6jVar2.w = z2;
                        b6jVar2.z = (byte) 13;
                        objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                        b6jVar = b6jVar2;
                        if (objH != jc3Var) {
                            if (((Number) objH).intValue() > 0) {
                                z3 = z;
                            } else {
                                z3 = false;
                            }
                            b6jVar.w = z2;
                            b6jVar.x = z3;
                            b6jVar.z = (byte) 14;
                            z4 = z;
                            int i1110 = i;
                            i3 = i1110;
                            i4 = i5;
                            z5 = false;
                            objM2 = leg.M0(b6jVar, new du4(str2, i1110, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                            if (objM2 != jc3Var) {
                                z6 = z2;
                                z7 = z3;
                                if (((Number) objM2).intValue() > 0) {
                                    z8 = z4;
                                } else {
                                    z8 = z5;
                                }
                                if (z7) {
                                }
                                ja3 ja3Var116 = null;
                                w6jVar = w6jVar2;
                                z5j z5jVar11117 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var116, (byte) 0);
                                z5j z5jVar11118 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var116, (byte) 1);
                                b6jVar.w = z6;
                                b6jVar.x = z7;
                                b6jVar.y = z8;
                                b6jVar.z = (byte) 15;
                                objD = w6jVar.d(z5jVar11117, z5jVar11118, b6jVar);
                                if (objD != jc3Var) {
                                    z9 = z6;
                                    String str117 = (String) objD;
                                    bugVar = w6jVar.h;
                                    wv0Var = w6jVar.a;
                                    vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str117, null, null, null, 0L, null, null, null, null, false, 262017);
                                    b6jVar.w = z9;
                                    b6jVar.x = z7;
                                    b6jVar.y = z8;
                                    b6jVar.z = (byte) 16;
                                    if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                        return woiVar;
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 11:
                d26.N(obj);
                objM1 = obj;
                str2 = str3;
                w6jVar2 = w6jVar2;
                z = true;
                ja3Var2 = null;
                i = i6;
                jc3Var = jc3Var2;
                if (((Number) objM1).intValue() > 0) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                vh9 vh9Var11119 = wh9.Companion;
                b6jVar2.w = z2;
                b6jVar2.z = (byte) 12;
                utgVar = utgVar2;
                if (utgVar.h(rmg.w, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2) != jc3Var) {
                    vh9 vh9Var111110 = wh9.Companion;
                    b6jVar2.w = z2;
                    b6jVar2.z = (byte) 13;
                    objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                    b6jVar = b6jVar2;
                    if (objH != jc3Var) {
                        if (((Number) objH).intValue() > 0) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                        b6jVar.w = z2;
                        b6jVar.x = z3;
                        b6jVar.z = (byte) 14;
                        z4 = z;
                        int i1111 = i;
                        i3 = i1111;
                        i4 = i5;
                        z5 = false;
                        objM2 = leg.M0(b6jVar, new du4(str2, i1111, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                        if (objM2 != jc3Var) {
                            z6 = z2;
                            z7 = z3;
                            if (((Number) objM2).intValue() > 0) {
                                z8 = z4;
                            } else {
                                z8 = z5;
                            }
                            if (z7) {
                            }
                            ja3 ja3Var117 = null;
                            w6jVar = w6jVar2;
                            z5j z5jVar11119 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var117, (byte) 0);
                            z5j z5jVar111110 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var117, (byte) 1);
                            b6jVar.w = z6;
                            b6jVar.x = z7;
                            b6jVar.y = z8;
                            b6jVar.z = (byte) 15;
                            objD = w6jVar.d(z5jVar11119, z5jVar111110, b6jVar);
                            if (objD != jc3Var) {
                                z9 = z6;
                                String str118 = (String) objD;
                                bugVar = w6jVar.h;
                                wv0Var = w6jVar.a;
                                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str118, null, null, null, 0L, null, null, null, null, false, 262017);
                                b6jVar.w = z9;
                                b6jVar.x = z7;
                                b6jVar.y = z8;
                                b6jVar.z = (byte) 16;
                                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                    return woiVar;
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 12:
                boolean z10 = b6jVar2.w;
                d26.N(obj);
                z2 = z10;
                str2 = str3;
                w6jVar2 = w6jVar2;
                utgVar = utgVar2;
                z = true;
                ja3Var2 = null;
                i = i6;
                jc3Var = jc3Var2;
                vh9 vh9Var111111 = wh9.Companion;
                b6jVar2.w = z2;
                b6jVar2.z = (byte) 13;
                objH = utgVar.h(rmg.u, b6jVar2.B, b6jVar2.C, b6jVar2.D, b6jVar2);
                b6jVar = b6jVar2;
                if (objH != jc3Var) {
                    if (((Number) objH).intValue() > 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    b6jVar.w = z2;
                    b6jVar.x = z3;
                    b6jVar.z = (byte) 14;
                    z4 = z;
                    int i1112 = i;
                    i3 = i1112;
                    i4 = i5;
                    z5 = false;
                    objM2 = leg.M0(b6jVar, new du4(str2, i1112, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                    if (objM2 != jc3Var) {
                        z6 = z2;
                        z7 = z3;
                        if (((Number) objM2).intValue() > 0) {
                            z8 = z4;
                        } else {
                            z8 = z5;
                        }
                        if (z7) {
                        }
                        ja3 ja3Var118 = null;
                        w6jVar = w6jVar2;
                        z5j z5jVar111111 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var118, (byte) 0);
                        z5j z5jVar111112 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var118, (byte) 1);
                        b6jVar.w = z6;
                        b6jVar.x = z7;
                        b6jVar.y = z8;
                        b6jVar.z = (byte) 15;
                        objD = w6jVar.d(z5jVar111111, z5jVar111112, b6jVar);
                        if (objD != jc3Var) {
                            z9 = z6;
                            String str119 = (String) objD;
                            bugVar = w6jVar.h;
                            wv0Var = w6jVar.a;
                            vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str119, null, null, null, 0L, null, null, null, null, false, 262017);
                            b6jVar.w = z9;
                            b6jVar.x = z7;
                            b6jVar.y = z8;
                            b6jVar.z = (byte) 16;
                            if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                                return woiVar;
                            }
                        }
                    }
                }
                return jc3Var;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z11 = b6jVar2.w;
                d26.N(obj);
                z2 = z11;
                str2 = str3;
                b6jVar = b6jVar2;
                w6jVar2 = w6jVar2;
                z = true;
                ja3Var2 = null;
                objH = obj;
                i = i6;
                jc3Var = jc3Var2;
                if (((Number) objH).intValue() > 0) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                b6jVar.w = z2;
                b6jVar.x = z3;
                b6jVar.z = (byte) 14;
                z4 = z;
                int i1113 = i;
                i3 = i1113;
                i4 = i5;
                z5 = false;
                objM2 = leg.M0(b6jVar, new du4(str2, i1113, i5, ja3Var2, (byte) 21), v2jVar.c.a, z4, false);
                if (objM2 != jc3Var) {
                    z6 = z2;
                    z7 = z3;
                    if (((Number) objM2).intValue() > 0) {
                        z8 = z4;
                    } else {
                        z8 = z5;
                    }
                    if (z7) {
                    }
                    ja3 ja3Var119 = null;
                    w6jVar = w6jVar2;
                    z5j z5jVar111113 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var119, (byte) 0);
                    z5j z5jVar111114 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var119, (byte) 1);
                    b6jVar.w = z6;
                    b6jVar.x = z7;
                    b6jVar.y = z8;
                    b6jVar.z = (byte) 15;
                    objD = w6jVar.d(z5jVar111113, z5jVar111114, b6jVar);
                    if (objD != jc3Var) {
                        z9 = z6;
                        String str1110 = (String) objD;
                        bugVar = w6jVar.h;
                        wv0Var = w6jVar.a;
                        vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str1110, null, null, null, 0L, null, null, null, null, false, 262017);
                        b6jVar.w = z9;
                        b6jVar.x = z7;
                        b6jVar.y = z8;
                        b6jVar.z = (byte) 16;
                        if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
            case 14:
                boolean z12 = b6jVar2.x;
                boolean z13 = b6jVar2.w;
                d26.N(obj);
                z7 = z12;
                z6 = z13;
                b6jVar = b6jVar2;
                w6jVar2 = w6jVar2;
                i4 = i5;
                z5 = false;
                objM2 = obj;
                jc3Var = jc3Var2;
                z4 = true;
                i3 = i6;
                if (((Number) objM2).intValue() > 0) {
                    z8 = z4;
                } else {
                    z8 = z5;
                }
                if (z7) {
                }
                ja3 ja3Var1110 = null;
                w6jVar = w6jVar2;
                z5j z5jVar111115 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var1110, (byte) 0);
                z5j z5jVar111116 = new z5j(w6jVar, b6jVar.B, b6jVar.C, b6jVar.D, ja3Var1110, (byte) 1);
                b6jVar.w = z6;
                b6jVar.x = z7;
                b6jVar.y = z8;
                b6jVar.z = (byte) 15;
                objD = w6jVar.d(z5jVar111115, z5jVar111116, b6jVar);
                if (objD != jc3Var) {
                    z9 = z6;
                    String str1111 = (String) objD;
                    bugVar = w6jVar.h;
                    wv0Var = w6jVar.a;
                    vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str1111, null, null, null, 0L, null, null, null, null, false, 262017);
                    b6jVar.w = z9;
                    b6jVar.x = z7;
                    b6jVar.y = z8;
                    b6jVar.z = (byte) 16;
                    if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            case 15:
                boolean z14 = b6jVar2.y;
                boolean z15 = b6jVar2.x;
                z9 = b6jVar2.w;
                d26.N(obj);
                z8 = z14;
                z7 = z15;
                i3 = i6;
                b6jVar = b6jVar2;
                w6jVar = w6jVar2;
                i4 = i5;
                objD = obj;
                jc3Var = jc3Var2;
                String str1112 = (String) objD;
                bugVar = w6jVar.h;
                wv0Var = w6jVar.a;
                vtgVar = new vtg(rmg.v, wh9.w, b6jVar.B, new Integer(i3), new Integer(i4), str1112, null, null, null, 0L, null, null, null, null, false, 262017);
                b6jVar.w = z9;
                b6jVar.x = z7;
                b6jVar.y = z8;
                b6jVar.z = (byte) 16;
                if (bugVar.b(wv0Var, vtgVar, b6jVar) != jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 16:
                d26.N(obj);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
