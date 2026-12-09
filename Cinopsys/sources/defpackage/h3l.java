package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class h3l extends x5l {
    public static final Pair P = new Pair("", 0L);
    public boolean A;
    public long B;
    public final e3l C;
    public final b3l D;
    public final bc4 E;
    public final b3l F;
    public final e3l G;
    public final e3l H;
    public boolean I;
    public final b3l J;
    public final e3l K;
    public final bc4 L;
    public final bc4 M;
    public final e3l N;
    public final fsc O;
    public SharedPreferences u;
    public SharedPreferences v;
    public a2l w;
    public final e3l x;
    public final bc4 y;
    public String z;

    public h3l(f4l f4lVar) {
        super(f4lVar);
        this.C = new e3l(this, "session_timeout", 1800000L);
        this.D = new b3l(this, "start_new_session", true);
        this.G = new e3l(this, "last_pause_time", 0L);
        this.H = new e3l(this, "session_id", 0L);
        this.E = new bc4(this, "non_personalized_ads");
        ual.m("last_received_uri_timestamps_by_source");
        this.F = new b3l(this, "allow_remote_dynamite", false);
        this.x = new e3l(this, "first_open_time", 0L);
        new e3l(this, "app_install_time", 0L);
        this.y = new bc4(this, "app_instance_id");
        this.J = new b3l(this, "deep_link_retrieval_complete", false);
        this.K = new e3l(this, "deep_link_retrieval_attempts", 0L);
        this.L = new bc4(this, "firebase_feature_rollouts");
        this.M = new bc4(this, "deferred_attribution_cache");
        this.N = new e3l(this, "deferred_attribution_cache_timestamp", 0L);
        this.O = new fsc(this);
    }

    @Override // defpackage.x5l
    public final boolean a0() {
        return true;
    }

    public final Pair d0(String str) {
        f4l f4lVar = (f4l) this.q;
        P();
        if (!g0().i(kzk.t)) {
            return new Pair("", Boolean.FALSE);
        }
        f4lVar.C.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = this.z;
        if (str2 != null && jElapsedRealtime < this.B) {
            return new Pair(str2, Boolean.valueOf(this.A));
        }
        this.B = f4lVar.v.g0(str, z0l.b) + jElapsedRealtime;
        try {
            hl hlVarA = il.a(f4lVar.q);
            this.z = "";
            String strA = hlVarA.a();
            if (strA != null) {
                this.z = strA;
            }
            this.A = hlVarA.b();
        } catch (Exception e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.E.b("Unable to get advertising id", e);
            this.z = "";
        }
        return new Pair(this.z, Boolean.valueOf(this.A));
    }

    public final SharedPreferences e0() {
        P();
        b0();
        ual.p(this.u);
        return this.u;
    }

    public final SharedPreferences f0() {
        P();
        b0();
        SharedPreferences sharedPreferences = this.v;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        f4l f4lVar = (f4l) this.q;
        String strValueOf = String.valueOf(f4lVar.q.getPackageName());
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        h2l h2lVar = k2lVar.F;
        String strConcat = strValueOf.concat("_preferences");
        h2lVar.b("Default prefs file", strConcat);
        SharedPreferences sharedPreferences2 = f4lVar.q.getSharedPreferences(strConcat, 0);
        this.v = sharedPreferences2;
        return sharedPreferences2;
    }

    public final lzk g0() {
        P();
        return lzk.c(e0().getInt("consent_source", 100), e0().getString("consent_settings", "G1"));
    }

    public final void h0(boolean z) {
        P();
        k2l k2lVar = ((f4l) this.q).x;
        f4l.m(k2lVar);
        k2lVar.F.b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = e0().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final boolean i0(long j) {
        return j - this.C.a() > this.G.a();
    }
}
