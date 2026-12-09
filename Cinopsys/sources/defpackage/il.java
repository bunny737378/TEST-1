package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class il {
    public ck1 a;
    public zyk b;
    public boolean c;
    public final Object d = new Object();
    public gtk e;
    public final Context f;
    public final long g;

    public il(Context context) {
        ual.p(context);
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext != null ? applicationContext : context;
        this.c = false;
        this.g = -1L;
    }

    public static hl a(Context context) {
        il ilVar = new il(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ilVar.c();
            hl hlVarE = ilVar.e();
            d(hlVarE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            ilVar.b();
            return hlVarE;
        } catch (Throwable th) {
            try {
                d(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                ilVar.b();
                throw th2;
            }
        }
    }

    public static void d(hl hlVar, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            map.put("app_context", "1");
            if (hlVar != null) {
                map.put("limit_ad_tracking", true != hlVar.b ? "0" : "1");
                String str = hlVar.c;
                if (str != null) {
                    map.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                map.put("error", th.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j));
            new dkk(map).start();
        }
    }

    public final void b() {
        ual.o("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f == null || this.a == null) {
                return;
            }
            try {
                if (this.c) {
                    d53.a().b(this.f, this.a);
                }
            } catch (Throwable th) {
                Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
            }
            this.c = false;
            this.b = null;
            this.a = null;
        }
    }

    public final void c() {
        ual.o("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.c) {
                b();
            }
            Context context = this.f;
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                int iB = e36.b.b(context, 12451000);
                if (iB != 0 && iB != 2) {
                    throw new IOException("Google Play services not available");
                }
                ck1 ck1Var = new ck1();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                try {
                    if (!d53.a().c(context, context.getClass().getName(), intent, ck1Var, 1, null)) {
                        throw new IOException("Connection failure");
                    }
                    this.a = ck1Var;
                    try {
                        IBinder iBinderA = ck1Var.a();
                        int i = rxk.f;
                        IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        this.b = iInterfaceQueryLocalInterface instanceof zyk ? (zyk) iInterfaceQueryLocalInterface : new owk(iBinderA);
                        this.c = true;
                    } catch (InterruptedException unused) {
                        throw new IOException("Interrupted exception");
                    } catch (Throwable th) {
                        throw new IOException(th);
                    }
                } catch (Throwable th2) {
                    throw new IOException(th2);
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new k46((byte) 0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    public final hl e() {
        hl hlVar;
        ual.o("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.c) {
                ual.p(this.a);
                ual.p(this.b);
                owk owkVar = (owk) this.b;
                owkVar.getClass();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                Parcel parcelA = owkVar.a(parcelObtain, 1);
                String string = parcelA.readString();
                parcelA.recycle();
                owk owkVar2 = (owk) this.b;
                owkVar2.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                int i = juk.a;
                parcelObtain2.writeInt(1);
                Parcel parcelA2 = owkVar2.a(parcelObtain2, 2);
                if (parcelA2.readInt() != 0) {
                }
                parcelA2.recycle();
                hlVar = new hl(string, z);
            } else {
                synchronized (this.d) {
                    try {
                        gtk gtkVar = this.e;
                        if (gtkVar == null || !gtkVar.v) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    c();
                    if (!this.c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    ual.p(this.a);
                    ual.p(this.b);
                    try {
                        owk owkVar3 = (owk) this.b;
                        owkVar3.getClass();
                        Parcel parcelObtain3 = Parcel.obtain();
                        parcelObtain3.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        Parcel parcelA3 = owkVar3.a(parcelObtain3, 1);
                        String string2 = parcelA3.readString();
                        parcelA3.recycle();
                        owk owkVar4 = (owk) this.b;
                        owkVar4.getClass();
                        Parcel parcelObtain4 = Parcel.obtain();
                        parcelObtain4.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        int i2 = juk.a;
                        parcelObtain4.writeInt(1);
                        Parcel parcelA4 = owkVar4.a(parcelObtain4, 2);
                        boolean z = parcelA4.readInt() != 0;
                        parcelA4.recycle();
                        hlVar = new hl(string2, z);
                    } catch (RemoteException e) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e);
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e2) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e2);
                }
            }
            throw th;
        }
        synchronized (this.d) {
            gtk gtkVar2 = this.e;
            if (gtkVar2 != null) {
                gtkVar2.u.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.g;
            if (j > 0) {
                this.e = new gtk(this, j);
            }
        }
        return hlVar;
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
