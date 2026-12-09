package defpackage;

import android.content.UriPermission;
import android.net.Uri;
import com.cinopsys.movieshows.CinopsysApp;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bc2 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public byte x;
    public boolean y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bc2(et5 et5Var, int i, e4a e4aVar, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = et5Var;
        this.x = i;
        this.A = e4aVar;
        this.B = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((bc2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((bc2) v((ja3) obj2, bool)).x(woiVar);
            default:
                return ((bc2) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        Object obj3 = this.A;
        switch (b) {
            case 0:
                return new bc2((byte) 0, ja3Var, (CinopsysApp) obj3, (l98) obj2);
            case 1:
                bc2 bc2Var = new bc2((byte) 1, ja3Var, (mp3) obj3, (ap3) obj2);
                bc2Var.y = ((Boolean) obj).booleanValue();
                return bc2Var;
            default:
                return new bc2((et5) this.z, this.x, (e4a) obj3, (e4a) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x010b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x012f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x0149  */
    /* JADX WARN: Code duplicated, block: B:70:0x014d  */
    /* JADX WARN: Code duplicated, block: B:73:0x015c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        n61 n61Var;
        boolean z;
        String str;
        Uri uri;
        l98 l98Var;
        List<UriPermission> persistedUriPermissions;
        Iterator<T> it;
        UriPermission uriPermission;
        Throwable th;
        c5g jycVar;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.B;
        Object obj3 = this.A;
        jc3 jc3Var = jc3.q;
        boolean z2 = true;
        switch (b) {
            case 0:
                CinopsysApp cinopsysApp = (CinopsysApp) obj3;
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    zj7 zj7Var = cinopsysApp.y;
                    if (zj7Var == null) {
                        e77.X("backupPreferencesManager");
                        throw null;
                    }
                    n61Var = (n61) zj7Var.getValue();
                    nj njVar = n61Var.g;
                    this.z = n61Var;
                    this.x = (byte) 1;
                    obj = bf3.v(njVar, this);
                    if (obj != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 == 1) {
                    n61Var = (n61) this.z;
                    d26.N(obj);
                } else {
                    if (b2 != 2) {
                        if (b2 == 3 || b2 == 4) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = this.y;
                    d26.N(obj);
                }
                str = (String) obj;
                if (str != null) {
                    uri = Uri.parse(str);
                } else {
                    uri = null;
                }
                if (uri != null) {
                    persistedUriPermissions = cinopsysApp.getContentResolver().getPersistedUriPermissions();
                    persistedUriPermissions.getClass();
                    if (persistedUriPermissions.isEmpty()) {
                        z2 = false;
                    } else {
                        it = persistedUriPermissions.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                uriPermission = (UriPermission) it.next();
                                if (e77.i(uriPermission.getUri(), uri) || !uriPermission.isWritePermission()) {
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z) {
                    return woiVar;
                }
                l98Var = (l98) obj2;
                if (z2) {
                    this.z = null;
                    this.y = z;
                    this.x = (byte) 3;
                    if (l98Var.b(x05.q, this) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    this.z = null;
                    this.y = z;
                    this.x = (byte) 4;
                    if (l98Var.c(false, this) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                nj njVar2 = n61Var.i;
                this.z = null;
                this.y = zBooleanValue;
                this.x = (byte) 2;
                Object objV = bf3.v(njVar2, this);
                if (objV != jc3Var) {
                    z = zBooleanValue;
                    obj = objV;
                    str = (String) obj;
                    if (str != null) {
                        uri = Uri.parse(str);
                    } else {
                        uri = null;
                    }
                    if (uri != null) {
                        persistedUriPermissions = cinopsysApp.getContentResolver().getPersistedUriPermissions();
                        persistedUriPermissions.getClass();
                        if (persistedUriPermissions.isEmpty()) {
                            it = persistedUriPermissions.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    uriPermission = (UriPermission) it.next();
                                    if (e77.i(uriPermission.getUri(), uri)) {
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    if (z) {
                        return woiVar;
                    }
                    l98Var = (l98) obj2;
                    if (z2) {
                        this.z = null;
                        this.y = z;
                        this.x = (byte) 3;
                        if (l98Var.b(x05.q, this) != jc3Var) {
                            return woiVar;
                        }
                    } else {
                        this.z = null;
                        this.y = z;
                        this.x = (byte) 4;
                        if (l98Var.c(false, this) != jc3Var) {
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
            case 1:
                ap3 ap3Var = (ap3) obj2;
                boolean z3 = this.y;
                byte b3 = this.x;
                try {
                    if (b3 == 0) {
                        d26.N(obj);
                        this.y = z3;
                        this.x = (byte) 1;
                        obj = ((mp3) obj3).h(z3, ap3Var, this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            th = (Throwable) this.z;
                            d26.N(obj);
                            jycVar = new jyc(th, ((Number) obj).intValue());
                            return new k3b(jycVar, Boolean.valueOf(z3));
                        }
                        d26.N(obj);
                    }
                    jycVar = (c5g) obj;
                    break;
                } catch (Throwable th2) {
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    this.z = th2;
                    this.y = z3;
                    this.x = (byte) 2;
                    Object objX = ((ap3) ap3Var.v(this, boolValueOf)).x(woiVar);
                    if (objX == jc3Var) {
                        return jc3Var;
                    }
                    obj = objX;
                    th = th2;
                }
                return new k3b(jycVar, Boolean.valueOf(z3));
            default:
                boolean z4 = this.y;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                final et5 et5Var = (et5) this.z;
                final byte b4 = this.x;
                final e4a e4aVar = (e4a) obj3;
                ba0 ba0Var = new ba0(e77.W(new et5() { // from class: g88
                    @Override // defpackage.et5
                    public final Object b() {
                        k3b k3bVar = (k3b) et5Var.b();
                        int iIntValue = ((Number) k3bVar.q).intValue();
                        int iIntValue2 = ((Number) k3bVar.t).intValue();
                        if (iIntValue2 <= 0 || iIntValue < iIntValue2 - b4 || !((Boolean) ((et5) e4aVar.getValue()).b()).booleanValue()) {
                            iIntValue2 = -1;
                        }
                        return Integer.valueOf(iIntValue2);
                    }
                }), (byte) 9);
                uo3 uo3Var = new uo3((e4a) obj2, (byte) 6);
                this.y = true;
                return ba0Var.a(uo3Var, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc2(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
    }
}
