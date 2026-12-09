package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class rp9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ j27 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rp9(String str, j27 j27Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = j27Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((rp9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        j27 j27Var = this.z;
        String str = this.y;
        switch (b) {
            case 0:
                rp9 rp9Var = new rp9(str, j27Var, ja3Var, (byte) 0);
                rp9Var.x = obj;
                return rp9Var;
            case 1:
                rp9 rp9Var2 = new rp9(str, j27Var, ja3Var, (byte) 1);
                rp9Var2.x = obj;
                return rp9Var2;
            case 2:
                rp9 rp9Var3 = new rp9(str, j27Var, ja3Var, (byte) 2);
                rp9Var3.x = obj;
                return rp9Var3;
            case 3:
                rp9 rp9Var4 = new rp9(str, j27Var, ja3Var, (byte) 3);
                rp9Var4.x = obj;
                return rp9Var4;
            case 4:
                rp9 rp9Var5 = new rp9(str, j27Var, ja3Var, (byte) 4);
                rp9Var5.x = obj;
                return rp9Var5;
            default:
                rp9 rp9Var6 = new rp9(str, j27Var, ja3Var, (byte) 5);
                rp9Var6.x = obj;
                return rp9Var6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c8 A[PHI: r9
      0x00c8: PHI (r9v87 int) = (r9v32 int), (r9v37 int) binds: [B:23:0x00c6, B:27:0x00d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00cb A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d3 A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00e2 A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e8 A[PHI: r9
      0x00e8: PHI (r9v86 int) = (r9v38 int), (r9v43 int) binds: [B:31:0x00e6, B:35:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00eb A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f3 A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0102  */
    /* JADX WARN: Code duplicated, block: B:39:0x0105 A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x010c  */
    /* JADX WARN: Code duplicated, block: B:42:0x010f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    /* JADX WARN: Code duplicated, block: B:46:0x0119 A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:49:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x0130  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x013e A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0145  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x014f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0152 A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x015c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0163 A[PHI: r9
      0x0163: PHI (r9v85 int) = (r9v72 int), (r9v76 int) binds: [B:70:0x0161, B:75:0x0170] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x016a A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0170  */
    /* JADX WARN: Code duplicated, block: B:76:0x0172 A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0183  */
    /* JADX WARN: Code duplicated, block: B:79:0x0186 A[Catch: all -> 0x01b9, TryCatch #2 {all -> 0x01b9, blocks: (B:5:0x0038, B:6:0x0086, B:10:0x0091, B:19:0x00b7, B:22:0x00c0, B:30:0x00e2, B:52:0x012a, B:55:0x0133, B:84:0x0194, B:79:0x0186, B:73:0x016a, B:76:0x0172, B:65:0x0152, B:58:0x013e, B:46:0x0119, B:39:0x0105, B:33:0x00eb, B:36:0x00f3, B:85:0x01a5, B:86:0x01ac, B:25:0x00cb, B:28:0x00d3, B:14:0x009c, B:17:0x00a6, B:87:0x01ad, B:88:0x01b4), top: B:298:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0190  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Integer num;
        boolean z;
        Double d;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Integer num2;
        Integer num3;
        boolean z6;
        Integer num4;
        Double d2;
        Integer num5;
        String strL;
        Integer num6;
        Integer num7;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String strL2;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Double d3;
        int i;
        boolean z15;
        boolean z16;
        byte b = this.w;
        String str = "Missing column 'backendId' for a NON-NULL value, column not found in result.";
        j27 j27Var = this.z;
        String str2 = this.y;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str2);
                try {
                    ((n9c) j27Var.u).j(jjdVarF0);
                    int iO = dtk.o(jjdVarF0, "showBackendId");
                    int iV = ual.v(jjdVarF0, "seasonNumber");
                    int iV2 = ual.v(jjdVarF0, "episodeNumber");
                    int iV3 = ual.v(jjdVarF0, "tmdbId");
                    int iV4 = ual.v(jjdVarF0, "watched");
                    int iV5 = ual.v(jjdVarF0, "watchedMinute");
                    int iV6 = ual.v(jjdVarF0, "rating");
                    int iV7 = ual.v(jjdVarF0, "ratingConfirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        int i2 = -1;
                        if (iO == -1) {
                            throw new IllegalStateException("Missing column 'showBackendId' for a NON-NULL value, column not found in result.");
                        }
                        String strL3 = jjdVarF0.L(iO);
                        int i3 = iV == -1 ? 0 : (int) jjdVarF0.getLong(iV);
                        int i4 = iV2 == -1 ? 0 : (int) jjdVarF0.getLong(iV2);
                        if (iV3 == -1) {
                            num = null;
                        } else if (jjdVarF0.isNull(iV3)) {
                            i2 = -1;
                            num = null;
                        } else {
                            num = new Integer((int) jjdVarF0.getLong(iV3));
                            i2 = -1;
                        }
                        if (iV4 == i2) {
                            z = false;
                        } else {
                            z = ((int) jjdVarF0.getLong(iV4)) != 0;
                        }
                        String strL4 = (iV5 == i2 || jjdVarF0.isNull(iV5)) ? null : jjdVarF0.L(iV5);
                        if (iV6 == i2) {
                            d = null;
                        } else if (jjdVarF0.isNull(iV6)) {
                            i2 = -1;
                            d = null;
                        } else {
                            d = new Double(jjdVarF0.getDouble(iV6));
                            i2 = -1;
                        }
                        if (iV7 == i2) {
                            z2 = false;
                        } else {
                            z2 = ((int) jjdVarF0.getLong(iV7)) != 0;
                        }
                        arrayList.add(new sm9(strL3, i3, i4, num, z, strL4, d, z2));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0(str2);
                try {
                    ((n9c) j27Var.u).j(jjdVarF1);
                    int iO2 = dtk.o(jjdVarF1, "isMovie");
                    int iV8 = ual.v(jjdVarF1, "backendId");
                    int iV9 = ual.v(jjdVarF1, "confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        boolean z17 = (iO2 == -1 || ((int) jjdVarF1.getLong(iO2)) == 0) ? false : true;
                        if (iV8 == -1) {
                            throw new IllegalStateException("Missing column 'backendId' for a NON-NULL value, column not found in result.");
                        }
                        arrayList2.add(new tm9(jjdVarF1.L(iV8), z17, (iV9 == -1 || ((int) jjdVarF1.getLong(iV9)) == 0) ? false : true));
                    }
                    jjdVarF1.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0(str2);
                try {
                    ((n9c) j27Var.u).j(jjdVarF2);
                    int iO3 = dtk.o(jjdVarF2, "isMovie");
                    int iV10 = ual.v(jjdVarF2, "backendId");
                    int iV11 = ual.v(jjdVarF2, "seasonNumber");
                    int iV12 = ual.v(jjdVarF2, "episodeNumber");
                    int iV13 = ual.v(jjdVarF2, "text");
                    int iV14 = ual.v(jjdVarF2, "confirmed");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        if (iO3 == -1) {
                            z3 = false;
                        } else {
                            z3 = ((int) jjdVarF2.getLong(iO3)) != 0;
                        }
                        if (iV10 == -1) {
                            throw new IllegalStateException("Missing column 'backendId' for a NON-NULL value, column not found in result.");
                        }
                        String strL5 = jjdVarF2.L(iV10);
                        int i5 = iV11 == -1 ? 0 : (int) jjdVarF2.getLong(iV11);
                        int i6 = iV12 == -1 ? 0 : (int) jjdVarF2.getLong(iV12);
                        if (iV13 == -1) {
                            throw new IllegalStateException("Missing column 'text' for a NON-NULL value, column not found in result.");
                        }
                        String strL6 = jjdVarF2.L(iV13);
                        if (iV14 == -1) {
                            z4 = false;
                        } else {
                            z4 = ((int) jjdVarF2.getLong(iV14)) != 0;
                        }
                        arrayList3.add(new dn9(i5, i6, strL5, strL6, z3, z4));
                    }
                    jjdVarF2.close();
                    return arrayList3;
                } catch (Throwable th3) {
                    jjdVarF2.close();
                    throw th3;
                }
            case 3:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0(str2);
                try {
                    ((n9c) j27Var.u).j(jjdVarF3);
                    int iO4 = dtk.o(jjdVarF3, "isMovie");
                    int iV15 = ual.v(jjdVarF3, "titleId");
                    int iV16 = ual.v(jjdVarF3, "seasonNumber");
                    int iV17 = ual.v(jjdVarF3, "episodeNumber");
                    int iV18 = ual.v(jjdVarF3, "minute");
                    int iV19 = ual.v(jjdVarF3, "confirmed");
                    int iV20 = ual.v(jjdVarF3, "tmdbId");
                    int iV21 = ual.v(jjdVarF3, "playId");
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        int i7 = -1;
                        if (iO4 == -1) {
                            z5 = false;
                        } else {
                            z5 = ((int) jjdVarF3.getLong(iO4)) != 0;
                        }
                        if (iV15 == -1) {
                            throw new IllegalStateException("Missing column 'titleId' for a NON-NULL value, column not found in result.");
                        }
                        String strL7 = jjdVarF3.L(iV15);
                        if (iV16 == -1) {
                            num2 = null;
                        } else if (jjdVarF3.isNull(iV16)) {
                            i7 = -1;
                            num2 = null;
                        } else {
                            num2 = new Integer((int) jjdVarF3.getLong(iV16));
                            i7 = -1;
                        }
                        if (iV17 == i7) {
                            num3 = null;
                        } else if (jjdVarF3.isNull(iV17)) {
                            i7 = -1;
                            num3 = null;
                        } else {
                            num3 = new Integer((int) jjdVarF3.getLong(iV17));
                            i7 = -1;
                        }
                        if (iV18 == i7) {
                            throw new IllegalStateException("Missing column 'minute' for a NON-NULL value, column not found in result.");
                        }
                        String strL8 = jjdVarF3.L(iV18);
                        if (iV19 == i7) {
                            z6 = false;
                        } else {
                            z6 = ((int) jjdVarF3.getLong(iV19)) != 0;
                        }
                        if (iV20 == i7) {
                            num4 = null;
                        } else if (jjdVarF3.isNull(iV20)) {
                            i7 = -1;
                            num4 = null;
                        } else {
                            num4 = new Integer((int) jjdVarF3.getLong(iV20));
                            i7 = -1;
                        }
                        arrayList4.add(new qn9(z5, strL7, num2, num3, strL8, z6, num4, (iV21 == i7 || jjdVarF3.isNull(iV21)) ? null : jjdVarF3.L(iV21)));
                    }
                    jjdVarF3.close();
                    return arrayList4;
                } catch (Throwable th4) {
                    jjdVarF3.close();
                    throw th4;
                }
            case 4:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0(str2);
                try {
                    ((n9c) j27Var.u).j(jjdVarF4);
                    int iO5 = dtk.o(jjdVarF4, "showBackendId");
                    int iV22 = ual.v(jjdVarF4, "seasonNumber");
                    int iV23 = ual.v(jjdVarF4, "rating");
                    int iV24 = ual.v(jjdVarF4, "ratingConfirmed");
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        int i8 = -1;
                        if (iO5 == -1) {
                            throw new IllegalStateException("Missing column 'showBackendId' for a NON-NULL value, column not found in result.");
                        }
                        String strL9 = jjdVarF4.L(iO5);
                        int i9 = iV22 == -1 ? 0 : (int) jjdVarF4.getLong(iV22);
                        if (iV23 == -1) {
                            d2 = null;
                        } else if (jjdVarF4.isNull(iV23)) {
                            i8 = -1;
                            d2 = null;
                        } else {
                            d2 = new Double(jjdVarF4.getDouble(iV23));
                            i8 = -1;
                        }
                        arrayList5.add(new lp9(strL9, i9, d2, (iV24 == i8 || ((int) jjdVarF4.getLong(iV24)) == 0) ? false : true));
                    }
                    jjdVarF4.close();
                    return arrayList5;
                } catch (Throwable th5) {
                    jjdVarF4.close();
                    throw th5;
                }
            default:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0(str2);
                try {
                    ((n9c) j27Var.u).j(jjdVarF5);
                    int iO6 = dtk.o(jjdVarF5, "backendId");
                    int iV25 = ual.v(jjdVarF5, "tmdbId");
                    int iV26 = ual.v(jjdVarF5, "imdbId");
                    int iV27 = ual.v(jjdVarF5, "tvdbId");
                    int iV28 = ual.v(jjdVarF5, "title");
                    int iV29 = ual.v(jjdVarF5, "year");
                    int iV30 = ual.v(jjdVarF5, "isAnime");
                    int iV31 = ual.v(jjdVarF5, "watched");
                    int iV32 = ual.v(jjdVarF5, "watchedMinute");
                    int iV33 = ual.v(jjdVarF5, "inWatchlist");
                    int iV34 = ual.v(jjdVarF5, "watchlistConfirmed");
                    int iV35 = ual.v(jjdVarF5, "rating");
                    int iV36 = ual.v(jjdVarF5, "ratingConfirmed");
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        String str3 = str;
                        int i10 = -1;
                        if (iO6 == -1) {
                            throw new IllegalStateException(str3);
                        }
                        String strL10 = jjdVarF5.L(iO6);
                        if (iV25 != -1) {
                            if (jjdVarF5.isNull(iV25)) {
                                i10 = -1;
                            } else {
                                iV36 = iV36;
                                num5 = new Integer((int) jjdVarF5.getLong(iV25));
                                i10 = -1;
                            }
                            if (iV26 != i10 || jjdVarF5.isNull(iV26)) {
                                strL = null;
                            } else {
                                strL = jjdVarF5.L(iV26);
                            }
                            if (iV27 != i10) {
                                num6 = null;
                            } else if (jjdVarF5.isNull(iV27)) {
                                i10 = -1;
                                num6 = null;
                            } else {
                                num6 = new Integer((int) jjdVarF5.getLong(iV27));
                                i10 = -1;
                            }
                            if (iV28 != i10) {
                                throw new IllegalStateException("Missing column 'title' for a NON-NULL value, column not found in result.");
                            }
                            String strL11 = jjdVarF5.L(iV28);
                            if (iV29 != i10) {
                                num7 = null;
                            } else if (jjdVarF5.isNull(iV29)) {
                                i10 = -1;
                                num7 = null;
                            } else {
                                num7 = new Integer((int) jjdVarF5.getLong(iV29));
                                i10 = -1;
                            }
                            if (iV30 == i10) {
                                z8 = false;
                            } else {
                                if (((int) jjdVarF5.getLong(iV30)) != 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z7;
                                i10 = -1;
                            }
                            if (iV31 == i10) {
                                z10 = false;
                            } else {
                                if (((int) jjdVarF5.getLong(iV31)) != 0) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                z10 = z9;
                                i10 = -1;
                            }
                            if (iV32 != i10 || jjdVarF5.isNull(iV32)) {
                                strL2 = null;
                            } else {
                                strL2 = jjdVarF5.L(iV32);
                            }
                            if (iV33 == i10) {
                                z12 = false;
                            } else {
                                if (((int) jjdVarF5.getLong(iV33)) != 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z11;
                                i10 = -1;
                            }
                            if (iV34 == i10) {
                                z14 = false;
                            } else {
                                if (((int) jjdVarF5.getLong(iV34)) != 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                z14 = z13;
                                i10 = -1;
                            }
                            if (iV35 != i10) {
                                d3 = null;
                            } else if (jjdVarF5.isNull(iV35)) {
                                i10 = -1;
                                d3 = null;
                            } else {
                                i10 = -1;
                                d3 = new Double(jjdVarF5.getDouble(iV35));
                            }
                            i = iV36;
                            if (i == i10) {
                                z16 = false;
                            } else {
                                if (((int) jjdVarF5.getLong(i)) != 0) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                z16 = z15;
                            }
                            arrayList6.add(new wp9(strL10, num5, strL, num6, strL11, num7, z8, z10, strL2, z12, z14, d3, z16));
                            iV36 = i;
                            str = str3;
                            iO6 = iO6;
                        }
                        num5 = null;
                        if (iV26 != i10) {
                            strL = null;
                        } else {
                            strL = null;
                        }
                        if (iV27 != i10) {
                            num6 = null;
                        } else if (jjdVarF5.isNull(iV27)) {
                            i10 = -1;
                            num6 = null;
                        } else {
                            num6 = new Integer((int) jjdVarF5.getLong(iV27));
                            i10 = -1;
                        }
                        if (iV28 != i10) {
                            throw new IllegalStateException("Missing column 'title' for a NON-NULL value, column not found in result.");
                        }
                        String strL12 = jjdVarF5.L(iV28);
                        if (iV29 != i10) {
                            num7 = null;
                        } else if (jjdVarF5.isNull(iV29)) {
                            i10 = -1;
                            num7 = null;
                        } else {
                            num7 = new Integer((int) jjdVarF5.getLong(iV29));
                            i10 = -1;
                        }
                        if (iV30 == i10) {
                            z8 = false;
                        } else {
                            if (((int) jjdVarF5.getLong(iV30)) != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            z8 = z7;
                            i10 = -1;
                        }
                        if (iV31 == i10) {
                            z10 = false;
                        } else {
                            if (((int) jjdVarF5.getLong(iV31)) != 0) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9;
                            i10 = -1;
                        }
                        if (iV32 != i10) {
                            strL2 = null;
                        } else {
                            strL2 = null;
                        }
                        if (iV33 == i10) {
                            z12 = false;
                        } else {
                            if (((int) jjdVarF5.getLong(iV33)) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            z12 = z11;
                            i10 = -1;
                        }
                        if (iV34 == i10) {
                            z14 = false;
                        } else {
                            if (((int) jjdVarF5.getLong(iV34)) != 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            z14 = z13;
                            i10 = -1;
                        }
                        if (iV35 != i10) {
                            d3 = null;
                        } else if (jjdVarF5.isNull(iV35)) {
                            i10 = -1;
                            d3 = null;
                        } else {
                            i10 = -1;
                            d3 = new Double(jjdVarF5.getDouble(iV35));
                        }
                        i = iV36;
                        if (i == i10) {
                            z16 = false;
                        } else {
                            if (((int) jjdVarF5.getLong(i)) != 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            z16 = z15;
                        }
                        arrayList6.add(new wp9(strL10, num5, strL, num6, strL12, num7, z8, z10, strL2, z12, z14, d3, z16));
                        iV36 = i;
                        str = str3;
                        iO6 = iO6;
                    }
                    jjdVarF5.close();
                    return arrayList6;
                } catch (Throwable th6) {
                    jjdVarF5.close();
                    throw th6;
                }
        }
    }
}
