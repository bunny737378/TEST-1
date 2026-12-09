package defpackage;

import android.os.Parcel;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class qzk implements y8l, c3d, o2l {
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;
    public Object v;

    public qzk(onk onkVar, String str) {
        this.q = (byte) 6;
        this.t = jd1.c;
        this.u = d26.F(new fjk(this, onkVar));
        iik iikVar = new iik();
        iikVar.q = this;
        iikVar.t = str;
        this.v = d26.F(iikVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:11:0x0033 A[PHI: r10
      0x0033: PHI (r10v9 int) = (r10v1 int), (r10v0 int) binds: [B:9:0x0018, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x006a  */
    /* JADX WARN: Code duplicated, block: B:14:0x006d  */
    @Override // defpackage.y8l
    public final void a(int i, IOException iOException, byte[] bArr) {
        d2l d2lVar;
        u8l u8lVar = (u8l) this.t;
        u8lVar.P();
        xal xalVar = (xal) this.v;
        if (i == 200 || i == 204) {
            if (iOException == null) {
                k2l k2lVar = ((f4l) u8lVar.q).x;
                f4l.m(k2lVar);
                k2lVar.F.b("[sgtm] Upload succeeded for row_id", Long.valueOf(xalVar.q));
                d2lVar = d2l.u;
            } else {
                k2l k2lVar2 = ((f4l) u8lVar.q).x;
                f4l.m(k2lVar2);
                k2lVar2.A.d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(xalVar.q), Integer.valueOf(i), iOException);
                if (Arrays.asList(((String) z0l.v.a(null)).split(",")).contains(String.valueOf(i))) {
                    d2lVar = d2l.w;
                } else {
                    d2lVar = d2l.v;
                }
            }
        } else if (i == 304) {
            i = 304;
            if (iOException == null) {
                k2l k2lVar3 = ((f4l) u8lVar.q).x;
                f4l.m(k2lVar3);
                k2lVar3.F.b("[sgtm] Upload succeeded for row_id", Long.valueOf(xalVar.q));
                d2lVar = d2l.u;
            } else {
                k2l k2lVar4 = ((f4l) u8lVar.q).x;
                f4l.m(k2lVar4);
                k2lVar4.A.d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(xalVar.q), Integer.valueOf(i), iOException);
                if (Arrays.asList(((String) z0l.v.a(null)).split(",")).contains(String.valueOf(i))) {
                    d2lVar = d2l.w;
                } else {
                    d2lVar = d2l.v;
                }
            }
        } else {
            k2l k2lVar5 = ((f4l) u8lVar.q).x;
            f4l.m(k2lVar5);
            k2lVar5.A.d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(xalVar.q), Integer.valueOf(i), iOException);
            if (Arrays.asList(((String) z0l.v.a(null)).split(",")).contains(String.valueOf(i))) {
                d2lVar = d2l.w;
            } else {
                d2lVar = d2l.v;
            }
        }
        AtomicReference atomicReference = (AtomicReference) this.u;
        eal ealVarO = ((f4l) u8lVar.q).o();
        long j = xalVar.q;
        vnk vnkVar = new vnk(d2lVar.q, j, xalVar.x);
        ealVarO.P();
        ealVarO.a0();
        ealVarO.o0(new y9d(ealVarO, ealVarO.q0(true), vnkVar, false, (byte) 15));
        k2l k2lVar6 = ((f4l) u8lVar.q).x;
        f4l.m(k2lVar6);
        k2lVar6.F.c(Long.valueOf(j), d2lVar, "[sgtm] Updated status for row_id");
        synchronized (atomicReference) {
            atomicReference.set(d2lVar);
            atomicReference.notifyAll();
        }
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        bal balVar = (bal) ((cal) obj).u();
        t9l t9lVar = new t9l((y9l) this.t, (u78) this.v);
        String str = (String) this.u;
        Parcel parcelG = balVar.g();
        parcelG.writeString(str);
        stk.c(parcelG, t9lVar);
        balVar.H(parcelG, 28);
    }

    public final File b() {
        String str = (String) ((vfg) this.u).get();
        String str2 = (String) ((vfg) this.v).get();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3);
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        sb.append(".pb");
        return new File(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:6:0x0020, B:19:0x0066, B:22:0x008a, B:13:0x002d, B:15:0x0053, B:17:0x005e, B:18:0x0062), top: B:30:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0053 A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:6:0x0020, B:19:0x0066, B:22:0x008a, B:13:0x002d, B:15:0x0053, B:17:0x005e, B:18:0x0062), top: B:30:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x005e A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:6:0x0020, B:19:0x0066, B:22:0x008a, B:13:0x002d, B:15:0x0053, B:17:0x005e, B:18:0x0062), top: B:30:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[Catch: all -> 0x00a2, TryCatch #0 {all -> 0x00a2, blocks: (B:6:0x0020, B:19:0x0066, B:22:0x008a, B:13:0x002d, B:15:0x0053, B:17:0x005e, B:18:0x0062), top: B:30:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0066 A[Catch: all -> 0x00a2, PHI: r10
      0x0066: PHI (r10v7 int) = (r10v1 int), (r10v0 int) binds: [B:12:0x002b, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a2, blocks: (B:6:0x0020, B:19:0x0066, B:22:0x008a, B:13:0x002d, B:15:0x0053, B:17:0x005e, B:18:0x0062), top: B:30:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.o2l
    public final void c(String str, int i, IOException iOException, byte[] bArr, Map map) {
        u2l u2lVar;
        wzk wzkVar;
        String strSubstring;
        Object obj;
        switch (this.q) {
            case 4:
                ((sbl) this.v).y(true, i, iOException, bArr, (String) this.u, (ArrayList) this.t, map);
                return;
            default:
                long j = ((wbl) this.t).a;
                sbl sblVar = (sbl) this.v;
                String str2 = (String) this.u;
                sblVar.g().P();
                sblVar.n0();
                if (bArr == null) {
                    try {
                        bArr = new byte[0];
                    } finally {
                        sblVar.N = false;
                        sblVar.P();
                    }
                }
                if (i == 200) {
                    if (iOException == null) {
                        wzk wzkVar2 = sblVar.u;
                        sbl.W(wzkVar2);
                        wzkVar2.l0(Long.valueOf(j));
                        sblVar.d().F.c(str2, Integer.valueOf(i), "Successfully uploaded batch from upload queue. appId, status");
                        u2lVar = sblVar.t;
                        sbl.W(u2lVar);
                        if (u2lVar.e0()) {
                            wzkVar = sblVar.u;
                            sbl.W(wzkVar);
                            if (wzkVar.k0(str2)) {
                                sblVar.u(str2);
                            } else {
                                sblVar.O();
                            }
                        } else {
                            sblVar.O();
                        }
                    } else {
                        String str3 = new String(bArr, StandardCharsets.UTF_8);
                        strSubstring = str3.substring(0, Math.min(32, str3.length()));
                        h2l h2lVar = sblVar.d().C;
                        Integer numValueOf = Integer.valueOf(i);
                        obj = iOException;
                        if (iOException == null) {
                            obj = strSubstring;
                        }
                        h2lVar.d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf, obj);
                        wzk wzkVar3 = sblVar.u;
                        sbl.W(wzkVar3);
                        wzkVar3.p0(Long.valueOf(j));
                        sblVar.O();
                    }
                } else if (i == 204) {
                    i = 204;
                    if (iOException == null) {
                        wzk wzkVar4 = sblVar.u;
                        sbl.W(wzkVar4);
                        wzkVar4.l0(Long.valueOf(j));
                        sblVar.d().F.c(str2, Integer.valueOf(i), "Successfully uploaded batch from upload queue. appId, status");
                        u2lVar = sblVar.t;
                        sbl.W(u2lVar);
                        if (u2lVar.e0()) {
                            wzkVar = sblVar.u;
                            sbl.W(wzkVar);
                            if (wzkVar.k0(str2)) {
                                sblVar.u(str2);
                            } else {
                                sblVar.O();
                            }
                        } else {
                            sblVar.O();
                        }
                    } else {
                        String str4 = new String(bArr, StandardCharsets.UTF_8);
                        strSubstring = str4.substring(0, Math.min(32, str4.length()));
                        h2l h2lVar2 = sblVar.d().C;
                        Integer numValueOf2 = Integer.valueOf(i);
                        obj = iOException;
                        if (iOException == null) {
                            obj = strSubstring;
                        }
                        h2lVar2.d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf2, obj);
                        wzk wzkVar5 = sblVar.u;
                        sbl.W(wzkVar5);
                        wzkVar5.p0(Long.valueOf(j));
                        sblVar.O();
                    }
                } else {
                    String str5 = new String(bArr, StandardCharsets.UTF_8);
                    strSubstring = str5.substring(0, Math.min(32, str5.length()));
                    h2l h2lVar3 = sblVar.d().C;
                    Integer numValueOf3 = Integer.valueOf(i);
                    obj = iOException;
                    if (iOException == null) {
                        obj = strSubstring;
                    }
                    h2lVar3.d("Network upload failed. Will retry later. appId, status, error", str2, numValueOf3, obj);
                    wzk wzkVar6 = sblVar.u;
                    sbl.W(wzkVar6);
                    wzkVar6.p0(Long.valueOf(j));
                    sblVar.O();
                }
                return;
        }
    }

    public final void d(String str) {
        this.u = str;
    }

    public final void e(boolean z) {
        this.t = Boolean.valueOf(z);
    }

    public final void f() {
        this.v = Boolean.TRUE;
    }

    public final u17 g() {
        Boolean bool = (Boolean) this.t;
        if (bool == null) {
            ds.r("allowTestKeys must be set");
            return null;
        }
        if (((Boolean) this.v) != null) {
            return new u17((String) this.u, bool.booleanValue(), ((Boolean) this.v).booleanValue());
        }
        ds.r("isGoogleOrPlatformOnly must be set");
        return null;
    }

    public /* synthetic */ qzk(Object obj, Serializable serializable, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = serializable;
        this.v = obj2;
    }

    public /* synthetic */ qzk(sbl sblVar, String str, Object obj, byte b) {
        this.q = b;
        this.u = str;
        this.t = obj;
        this.v = sblVar;
    }

    public /* synthetic */ qzk() {
        this.q = (byte) 7;
        this.u = null;
        this.t = null;
        this.v = null;
    }
}
