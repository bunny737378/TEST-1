package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class a0l extends ksk {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0l(Object obj, a6l a6lVar, byte b) {
        super(a6lVar);
        this.e = b;
        this.f = obj;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0207  */
    /* JADX WARN: Code duplicated, block: B:88:0x037c  */
    @Override // defpackage.ksk
    public final void a() {
        boolean z;
        boolean z2;
        fsk fskVar;
        boolean z3;
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 0:
                ((pq0) obj).l();
                break;
            case 1:
                b2l b2lVar = (b2l) obj;
                b2lVar.d().F.a("[sgtm] Starting client upload from DelayedRunnable");
                u8l u8lVar = ((f4l) b2lVar.q).E;
                f4l.l(u8lVar);
                u8lVar.g0(new m70((Object) this, (byte) 19));
                break;
            case 2:
                j2l j2lVar = (j2l) obj;
                j2lVar.e0();
                j2lVar.d().F.a("Starting upload from DelayedRunnable");
                j2lVar.t.r();
                break;
            case 3:
                u8l u8lVar2 = (u8l) obj;
                f4l f4lVar = (f4l) u8lVar2.q;
                if (f4lVar.v.j0(null, z0l.m1) && (fskVar = f4lVar.N) != null) {
                    ual.p(fskVar);
                    fskVar.P();
                    f4l f4lVar2 = (f4l) fskVar.q;
                    String strF0 = f4lVar2.q().f0();
                    zrk zrkVar = f4lVar2.v;
                    d9l d9lVar = f4lVar2.G;
                    h3l h3lVar = f4lVar2.w;
                    k2l k2lVar = f4lVar2.x;
                    Boolean boolL0 = zrkVar.l0("google_analytics_adid_collection_enabled");
                    if (boolL0 == null || boolL0.booleanValue()) {
                        f4l.k(h3lVar);
                        Pair pairD0 = h3lVar.d0(strF0);
                        if (((Boolean) pairD0.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairD0.first)) {
                            f4l.m(k2lVar);
                            k2lVar.F.a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                        } else {
                            f4l.m(d9lVar);
                            if (d9lVar.d0()) {
                                StringBuilder sb = new StringBuilder();
                                if (f4lVar2.o().j0()) {
                                    u8l u8lVar3 = f4lVar2.E;
                                    f4l.l(u8lVar3);
                                    ask askVarF0 = u8lVar3.f0();
                                    Bundle bundle = askVarF0 != null ? askVarF0.q : null;
                                    if (bundle == null) {
                                        int i = fskVar.t;
                                        fskVar.t = i + 1;
                                        z = i < 10;
                                        f4l.m(k2lVar);
                                        h2l h2lVar = k2lVar.E;
                                        StringBuilder sb2 = new StringBuilder(69);
                                        sb2.append("Failed to retrieve DMA consent from the service, ");
                                        h2lVar.b(tb2.q(sb2, i < 10 ? "Retrying." : "Skipping.", " retryCount"), Integer.valueOf(fskVar.t));
                                        z3 = z;
                                    } else {
                                        lzk lzkVarB = lzk.b(100, bundle);
                                        sb.append("&gcs=");
                                        sb.append(lzkVarB.f());
                                        hzk hzkVarC = hzk.c(100, bundle);
                                        String str = hzkVarC.d;
                                        sb.append("&dma=");
                                        sb.append(!Objects.equals(hzkVarC.c, Boolean.FALSE) ? 1 : 0);
                                        if (!TextUtils.isEmpty(str)) {
                                            sb.append("&dma_cps=");
                                            sb.append(str);
                                        }
                                        int i2 = !Objects.equals(hzk.d(bundle), Boolean.TRUE) ? 1 : 0;
                                        sb.append("&npa=");
                                        sb.append(i2);
                                        f4l.m(k2lVar);
                                        k2lVar.F.b("Consent query parameters to Bow", sb);
                                    }
                                    if (z3) {
                                        u8lVar2.G.b(2000L);
                                    }
                                }
                                gcl gclVar = f4lVar2.A;
                                f4l.k(gclVar);
                                ((f4l) f4lVar2.q().q).v.f0();
                                URL urlX0 = gclVar.X0(h3lVar.K.a() - 1, strF0, (String) pairD0.first, sb.toString());
                                if (urlX0 != null) {
                                    f4l.m(d9lVar);
                                    vmb vmbVar = new vmb((Object) fskVar, (byte) 17);
                                    d9lVar.b0();
                                    n0l n0lVar = ((f4l) d9lVar.q).y;
                                    f4l.m(n0lVar);
                                    n0lVar.m0(new s2l(d9lVar, strF0, urlX0, (byte[]) null, (HashMap) null, vmbVar));
                                }
                            } else {
                                f4l.m(k2lVar);
                                k2lVar.A.a("Network is not available for Deferred Deep Link request. Skipping");
                            }
                        }
                    } else {
                        f4l.m(k2lVar);
                        k2lVar.F.a("ADID collection is disabled from Manifest. Skipping");
                    }
                    z3 = false;
                    if (z3) {
                        u8lVar2.G.b(2000L);
                    }
                } else {
                    k2l k2lVar2 = f4lVar.x;
                    n0l n0lVar2 = f4lVar.y;
                    f4l.m(n0lVar2);
                    n0lVar2.P();
                    d9l d9lVar2 = f4lVar.G;
                    f4l.m(d9lVar2);
                    f4l.m(d9lVar2);
                    String strF1 = f4lVar.q().f0();
                    Boolean boolL1 = f4lVar.v.l0("google_analytics_adid_collection_enabled");
                    if (boolL1 == null || boolL1.booleanValue()) {
                        h3l h3lVar2 = f4lVar.w;
                        f4l.k(h3lVar2);
                        Pair pairD1 = h3lVar2.d0(strF1);
                        if (((Boolean) pairD1.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairD1.first)) {
                            f4l.m(k2lVar2);
                            k2lVar2.F.a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                        } else {
                            f4l.m(d9lVar2);
                            if (d9lVar2.d0()) {
                                StringBuilder sb3 = new StringBuilder();
                                if (f4lVar.o().j0()) {
                                    u8l u8lVar4 = f4lVar.E;
                                    f4l.l(u8lVar4);
                                    ask askVarF1 = u8lVar4.f0();
                                    Bundle bundle2 = askVarF1 != null ? askVarF1.q : null;
                                    if (bundle2 == null) {
                                        int i3 = f4lVar.U;
                                        f4lVar.U = i3 + 1;
                                        z = i3 < 10;
                                        f4l.m(k2lVar2);
                                        h2l h2lVar2 = k2lVar2.E;
                                        StringBuilder sb4 = new StringBuilder(69);
                                        sb4.append("Failed to retrieve DMA consent from the service, ");
                                        h2lVar2.b(tb2.q(sb4, i3 < 10 ? "Retrying." : "Skipping.", " retryCount"), Integer.valueOf(f4lVar.U));
                                        z2 = z;
                                    } else {
                                        lzk lzkVarB2 = lzk.b(100, bundle2);
                                        sb3.append("&gcs=");
                                        sb3.append(lzkVarB2.f());
                                        hzk hzkVarC2 = hzk.c(100, bundle2);
                                        String str2 = hzkVarC2.d;
                                        sb3.append("&dma=");
                                        sb3.append(!Objects.equals(hzkVarC2.c, Boolean.FALSE) ? 1 : 0);
                                        if (!TextUtils.isEmpty(str2)) {
                                            sb3.append("&dma_cps=");
                                            sb3.append(str2);
                                        }
                                        int i4 = !Objects.equals(hzk.d(bundle2), Boolean.TRUE) ? 1 : 0;
                                        sb3.append("&npa=");
                                        sb3.append(i4);
                                        f4l.m(k2lVar2);
                                        k2lVar2.F.b("Consent query parameters to Bow", sb3);
                                    }
                                    if (z2) {
                                        u8lVar2.G.b(2000L);
                                    }
                                }
                                gcl gclVar2 = f4lVar.A;
                                f4l.k(gclVar2);
                                ((f4l) f4lVar.q().q).v.f0();
                                URL urlX1 = gclVar2.X0(h3lVar2.K.a() - 1, strF1, (String) pairD1.first, sb3.toString());
                                if (urlX1 != null) {
                                    f4l.m(d9lVar2);
                                    l3l l3lVar = new l3l(f4lVar);
                                    d9lVar2.b0();
                                    n0l n0lVar3 = ((f4l) d9lVar2.q).y;
                                    f4l.m(n0lVar3);
                                    n0lVar3.m0(new s2l(d9lVar2, strF1, urlX1, (byte[]) null, (HashMap) null, l3lVar));
                                }
                            } else {
                                f4l.m(k2lVar2);
                                k2lVar2.A.a("Network is not available for Deferred Deep Link request. Skipping");
                            }
                        }
                    } else {
                        f4l.m(k2lVar2);
                        k2lVar2.F.a("ADID collection is disabled from Manifest. Skipping");
                    }
                    z2 = false;
                    if (z2) {
                        u8lVar2.G.b(2000L);
                    }
                }
                break;
            default:
                sbl sblVar = (sbl) obj;
                sblVar.g().P();
                wzk wzkVar = sblVar.u;
                sbl.W(wzkVar);
                List listJ0 = wzkVar.j0(null, yal.d(g2l.w), 1);
                if (!listJ0.isEmpty()) {
                    String str3 = ((wbl) listJ0.get(0)).b;
                    sblVar.d().F.b("[sgtm] Processing next sGTM batch for app", str3);
                    sblVar.e().getClass();
                    sblVar.b0 = SystemClock.elapsedRealtime();
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    intent.setPackage(str3);
                    sbl.U(sblVar.E.q, intent);
                }
                sblVar.G();
                break;
        }
    }
}
