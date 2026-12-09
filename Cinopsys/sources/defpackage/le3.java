package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final class le3 extends epd {
    public final /* synthetic */ byte e;
    public final /* synthetic */ String f;
    public final /* synthetic */ ne3 g;

    public /* synthetic */ le3(ne3 ne3Var, String str, byte b) {
        this.e = b;
        this.g = ne3Var;
        this.f = str;
    }

    @Override // defpackage.epd
    public final void f0() {
        byte b = this.e;
        final String str = this.f;
        ne3 ne3Var = this.g;
        switch (b) {
            case 0:
                final ocd ocdVar = ne3Var.s;
                if (Build.VERSION.SDK_INT >= 37) {
                    ((Boolean) ocdVar.f(new Supplier() { // from class: mcd
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            ocd ocdVar2 = ocdVar;
                            ArrayList arrayList = ocdVar2.c;
                            if (!arrayList.removeIf(new gcd(str, (byte) 1)) || ocd.b(ocdVar2.b, arrayList)) {
                                return Boolean.TRUE;
                            }
                            Log.e("FirebaseCrashlytics", "Unable to remove and flush an in progress upload", null);
                            return Boolean.FALSE;
                        }
                    })).getClass();
                }
                break;
            default:
                final ocd ocdVar2 = ne3Var.s;
                if (Build.VERSION.SDK_INT >= 37) {
                    ((Boolean) ocdVar2.f(new Supplier() { // from class: mcd
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            ocd ocdVar3 = ocdVar2;
                            ArrayList arrayList = ocdVar3.c;
                            if (!arrayList.removeIf(new gcd(str, (byte) 1)) || ocd.b(ocdVar3.b, arrayList)) {
                                return Boolean.TRUE;
                            }
                            Log.e("FirebaseCrashlytics", "Unable to remove and flush an in progress upload", null);
                            return Boolean.FALSE;
                        }
                    })).getClass();
                }
                break;
        }
    }

    @Override // defpackage.epd
    public final void g0(final String str) {
        switch (this.e) {
            case 1:
                final ocd ocdVar = this.g.s;
                if (Build.VERSION.SDK_INT >= 37) {
                    final String str2 = this.f;
                    ((Boolean) ocdVar.f(new Supplier() { // from class: hcd
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            final ocd ocdVar2 = ocdVar;
                            Optional optionalFindFirst = ocdVar2.c.stream().filter(new gcd(str2, (byte) 0)).findFirst();
                            final String str3 = str;
                            return (Boolean) optionalFindFirst.map(new Function() { // from class: jcd
                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    ncd ncdVar = (ncd) obj;
                                    ncdVar.c = str3;
                                    ocd ocdVar3 = ocdVar2;
                                    if (ocd.b(ocdVar3.b, ocdVar3.c)) {
                                        return Boolean.TRUE;
                                    }
                                    Log.e("FirebaseCrashlytics", "Unable to update handle and flush an in progress upload", null);
                                    ncdVar.c = null;
                                    return Boolean.FALSE;
                                }
                            }).orElse(Boolean.FALSE);
                        }
                    })).getClass();
                }
                break;
        }
    }
}
