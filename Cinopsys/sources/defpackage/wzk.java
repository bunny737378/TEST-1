package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class wzk extends bbl {
    public final vzk v;
    public final yw w;
    public static final String[] x = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] y = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};
    public static final String[] z = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] A = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;", "last_diagnostics_signal_upload_timestamp", "ALTER TABLE apps ADD COLUMN last_diagnostics_signal_upload_timestamp INTEGER;", "last_session_checkpoint_timestamp", "ALTER TABLE apps ADD COLUMN last_session_checkpoint_timestamp INTEGER;", "is_app_in_background", "ALTER TABLE apps ADD COLUMN is_app_in_background INTEGER;", "session_timeout_millis", "ALTER TABLE apps ADD COLUMN session_timeout_millis INTEGER;"};
    public static final String[] B = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;", "elapsed_time", "ALTER TABLE raw_events ADD COLUMN elapsed_time INTEGER;"};
    public static final String[] C = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;", "events_count", "ALTER TABLE queue ADD COLUMN events_count INTEGER;"};
    public static final String[] D = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] E = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] F = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] G = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] H = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    public static final String[] I = {"sum", "ALTER TABLE diagnostic_signals ADD COLUMN sum INTEGER;"};

    public wzk(sbl sblVar) {
        super(sblVar);
        this.w = new yw(((f4l) this.q).C);
        zrk zrkVar = ((f4l) this.q).v;
        this.v = new vzk(this, ((f4l) this.q).q);
    }

    public static final String D0(ArrayList arrayList) {
        return arrayList.isEmpty() ? "" : lra.p(" AND (upload_type IN (", TextUtils.join(", ", arrayList), "))");
    }

    public static final void t0(ContentValues contentValues, Object obj) {
        ual.m("value");
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            ds.i("Invalid value type");
        }
    }

    public final void A0(String str, String str2) {
        ual.m(str2);
        P();
        b0();
        try {
            S0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.x.c(k2l.d0(str2), e, "Error deleting snapshot. appId");
        }
    }

    public final wbl B0(long j, String str, byte[] bArr, String str2, String str3, int i, int i2, long j2, long j3, long j4) {
        g2l g2lVar;
        f4l f4lVar = (f4l) this.q;
        if (TextUtils.isEmpty(str2)) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.E.a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            e7l e7lVar = (e7l) ybl.L0(g7l.A(), bArr);
            g2l[] g2lVarArrValues = g2l.values();
            int length = g2lVarArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    g2lVar = g2l.y;
                    break;
                }
                g2lVar = g2lVarArrValues[i3];
                if (g2lVar.q == i) {
                    break;
                }
                i3++;
            }
            g2l g2lVar2 = g2lVar;
            if (g2lVar2 != g2l.u && g2lVar2 != g2l.x && i2 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((g7l) e7lVar.t).t()).iterator();
                while (it.hasNext()) {
                    i7l i7lVar = (i7l) ((k7l) it.next()).k();
                    i7lVar.c();
                    ((k7l) i7lVar.t).Y0(i2);
                    arrayList.add((k7l) i7lVar.e());
                }
                e7lVar.c();
                ((g7l) e7lVar.t).F();
                e7lVar.c();
                ((g7l) e7lVar.t).E(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                for (String str4 : str3.split("\r\n")) {
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit = str4.split("=", 2);
                    if (strArrSplit.length != 2) {
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.x.b("Invalid upload header: ", str4);
                        break;
                    }
                    map.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            return new wbl(j, str, (g7l) e7lVar.e(), str2, map, g2lVar2, j2, j3, j4, i2);
        } catch (IOException e) {
            k2l k2lVar3 = f4lVar.x;
            f4l.m(k2lVar3);
            k2lVar3.x.c(str, e, "Failed to queue MeasurementBatch from upload_queue. appId");
            return null;
        }
    }

    public final String C0() {
        ((f4l) this.q).C.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + ((Long) z0l.c0.a(null)) + ")";
        String strQ = cg5.q(bjb.u(jCurrentTimeMillis, "(upload_type != 1 AND ABS(creation_timestamp - ", ") > "), ((Long) z0l.b0.a(null)).longValue(), ")");
        StringBuilder sb = new StringBuilder(lra.e(str.length(), 5, strQ.length(), 1));
        sb.append('(');
        sb.append(str);
        sb.append(" OR ");
        sb.append(strQ);
        sb.append(')');
        return sb.toString();
    }

    public final boolean E0(String str, String str2) {
        return u0("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final long F0(String str) {
        ual.m(str);
        return v0("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final void G0(String str, Long l, long j, n6l n6lVar) {
        P();
        b0();
        ual.p(n6lVar);
        ual.m(str);
        f4l f4lVar = (f4l) this.q;
        byte[] bArrA = n6lVar.a();
        k2l k2lVar = f4lVar.x;
        k2l k2lVar2 = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.F.c(f4lVar.B.a(str), Integer.valueOf(bArrA.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", bArrA);
        try {
            if (S0().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                f4l.m(k2lVar2);
                k2lVar2.x.b("Failed to insert complex main event (got -1). appId", k2l.d0(str));
            }
        } catch (SQLiteException e) {
            f4l.m(k2lVar2);
            k2lVar2.x.c(k2l.d0(str), e, "Error storing complex main event. appId");
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[LOOP:2: B:44:0x0118->B:119:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0110  */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    public final void H0(String str, Long l, String str2, Bundle bundle) throws Throwable {
        x85 x85Var;
        k2l k2lVar;
        Bundle bundle2;
        long j;
        String str3;
        ContentValues contentValues;
        k2l k2lVar2;
        k7l k7lVar;
        Iterator it;
        wzk wzkVar = this;
        String str4 = str;
        f4l f4lVar = (f4l) wzkVar.q;
        ual.p(bundle);
        wzkVar.P();
        wzkVar.b0();
        if (l != null) {
            long jLongValue = l.longValue();
            x85Var = new x85();
            x85Var.c = wzkVar;
            ual.m(str4);
            x85Var.b = str4;
            x85Var.a = wzkVar.v0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str4, String.valueOf(jLongValue)}, -1L);
        } else {
            x85Var = new x85();
            x85Var.c = wzkVar;
            ual.m(str4);
            x85Var.b = str4;
            x85Var.a = -1L;
        }
        x85 x85Var2 = x85Var;
        List<uzk> listE = x85Var2.e();
        while (!listE.isEmpty()) {
            for (uzk uzkVar : listE) {
                try {
                    if (!TextUtils.isEmpty(str2)) {
                        Cursor cursor = null;
                        k7l k7lVar2 = null;
                        Cursor cursor2 = null;
                        try {
                            try {
                                Cursor cursorQuery = wzkVar.S0().query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str4, Long.toString(uzkVar.b)}, null, null, "rowid", "2");
                                try {
                                    try {
                                        if (cursorQuery.moveToFirst()) {
                                            try {
                                                k7lVar = (k7l) ((i7l) ybl.L0(k7l.Z(), cursorQuery.getBlob(0))).e();
                                                try {
                                                    if (cursorQuery.moveToNext()) {
                                                        k2l k2lVar3 = f4lVar.x;
                                                        f4l.m(k2lVar3);
                                                        k2lVar3.A.b("Get multiple raw event metadata records, expected one. appId", k2l.d0(str4));
                                                    }
                                                    cursorQuery.close();
                                                    cursorQuery.close();
                                                } catch (SQLiteException e) {
                                                    e = e;
                                                    cursor = cursorQuery;
                                                    k2l k2lVar4 = f4lVar.x;
                                                    f4l.m(k2lVar4);
                                                    k2lVar4.x.c(k2l.d0(str4), e, "Data loss. Error selecting raw event. appId");
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                }
                                                k7lVar2 = k7lVar;
                                            } catch (IOException e2) {
                                                k2l k2lVar5 = f4lVar.x;
                                                f4l.m(k2lVar5);
                                                k2lVar5.x.c(k2l.d0(str4), e2, "Data loss. Failed to merge raw event metadata. appId");
                                                cursorQuery.close();
                                            }
                                            if (k7lVar2 != null) {
                                                it = k7lVar2.W1().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((e8l) it.next()).v().equals(str2)) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            k2l k2lVar6 = f4lVar.x;
                                            f4l.m(k2lVar6);
                                            k2lVar6.x.b("Raw event metadata record is missing. appId", k2l.d0(str4));
                                        }
                                        cursorQuery.close();
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor2 = cursorQuery;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    k7lVar = null;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            k7lVar = null;
                        }
                        if (k7lVar2 != null) {
                            it = k7lVar2.W1().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((e8l) it.next()).v().equals(str2)) {
                                    }
                                }
                            }
                        }
                    }
                    long jUpdate = S0().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j)});
                    if (jUpdate != 1) {
                        f4l.m(k2lVar);
                        k2lVar2 = k2lVar;
                        try {
                            k2lVar2.x.c(k2l.d0(str3), Long.valueOf(jUpdate), "Failed to update raw event. appId, updatedRows");
                        } catch (SQLiteException e5) {
                            e = e5;
                            f4l.m(k2lVar2);
                            k2lVar2.x.c(k2l.d0(str3), e, "Error updating raw event. appId");
                        }
                    }
                } catch (SQLiteException e6) {
                    e = e6;
                    k2lVar2 = k2lVar;
                }
                ybl yblVarA0 = wzkVar.a0();
                n6l n6lVar = uzkVar.d;
                Bundle bundle3 = new Bundle();
                for (v6l v6lVar : n6lVar.v()) {
                    if (v6lVar.B()) {
                        bundle3.putDouble(v6lVar.u(), v6lVar.C());
                    } else if (v6lVar.z()) {
                        bundle3.putFloat(v6lVar.u(), v6lVar.A());
                    } else if (v6lVar.x()) {
                        bundle3.putLong(v6lVar.u(), v6lVar.y());
                    } else if (v6lVar.v()) {
                        bundle3.putString(v6lVar.u(), v6lVar.w());
                    } else if (v6lVar.D().isEmpty()) {
                        k2l k2lVar7 = ((f4l) yblVarA0.q).x;
                        f4l.m(k2lVar7);
                        k2lVar7.x.b("Unexpected parameter type for parameter", v6lVar);
                    } else {
                        bundle3.putParcelableArray(v6lVar.u(), ybl.e0((sok) v6lVar.D()));
                    }
                }
                String string = bundle3.getString("_o");
                bundle3.remove("_o");
                String strY = n6lVar.y();
                if (string == null) {
                    string = "";
                }
                gcl gclVar = f4lVar.A;
                k2lVar = f4lVar.x;
                f4l.k(gclVar);
                if (strY.equals("_cmp")) {
                    bundle2 = new Bundle(bundle);
                    for (String str5 : bundle.keySet()) {
                        if (str5.startsWith("gad_")) {
                            bundle2.remove(str5);
                        }
                    }
                } else {
                    bundle2 = bundle;
                }
                gclVar.p0(bundle3, bundle2);
                rsk rskVar = new rsk((f4l) wzkVar.q, string, str4, n6lVar.y(), n6lVar.A(), n6lVar.I(), n6lVar.C(), bundle3);
                j = uzkVar.a;
                long j2 = uzkVar.b;
                boolean z2 = uzkVar.c;
                P();
                b0();
                str3 = rskVar.a;
                ual.m(str3);
                byte[] bArrA = a0().z0(rskVar).a();
                contentValues = new ContentValues();
                contentValues.put("app_id", str3);
                contentValues.put("name", rskVar.b);
                contentValues.put("timestamp", Long.valueOf(rskVar.d));
                contentValues.put("metadata_fingerprint", Long.valueOf(j2));
                contentValues.put("data", bArrA);
                contentValues.put("realtime", Integer.valueOf(z2 ? 1 : 0));
                contentValues.put("elapsed_time", Long.valueOf(rskVar.e));
                wzkVar = this;
                str4 = str;
            }
            listE = x85Var2.e();
            wzkVar = this;
            str4 = str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v0, types: [bbl, wzk, znk] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.database.Cursor] */
    public final lzk I0(String str) throws Throwable {
        Throwable th;
        SQLiteException e;
        f4l f4lVar = (f4l) this.q;
        ual.p(str);
        P();
        b0();
        ?? r2 = 0;
        lzkVarC = null;
        lzkVarC = null;
        lzk lzkVarC = null;
        try {
            try {
                this = S0().rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str});
                try {
                    if (this.moveToFirst()) {
                        lzkVarC = lzk.c(this.getInt(1), this.getString(0));
                    } else {
                        k2l k2lVar = f4lVar.x;
                        f4l.m(k2lVar);
                        k2lVar.F.a("No data found");
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.b("Error querying database.", e);
                    if (this != 0) {
                    }
                    if (lzkVarC == null) {
                        return lzk.c;
                    }
                    return lzkVarC;
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = this;
                if (r2 != 0) {
                    r2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            this = 0;
        } catch (Throwable th3) {
            th = th3;
            if (r2 != 0) {
                r2.close();
            }
            throw th;
        }
        this.close();
        if (lzkVarC == null) {
            return lzk.c;
        }
        return lzkVarC;
    }

    public final void J0(String str, lzk lzkVar) {
        ual.p(str);
        ual.p(lzkVar);
        P();
        b0();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", lzkVar.g());
        contentValues.put("consent_source", Integer.valueOf(lzkVar.b));
        x0(contentValues);
    }

    public final void K0(long j, long j2, String str, String str2, String str3) throws Throwable {
        Cursor cursor;
        long j3;
        f4l f4lVar = (f4l) this.q;
        P();
        b0();
        ual.p(str);
        ual.p(str3);
        ual.m(str2);
        try {
            SQLiteDatabase sQLiteDatabaseS0 = S0();
            String[] strArr = {str, str2, str3};
            zrk zrkVar = f4lVar.v;
            k2l k2lVar = f4lVar.x;
            xe8 xe8Var = f4lVar.C;
            boolean zJ0 = zrkVar.j0(str, z0l.k1);
            try {
                Cursor cursorQuery = sQLiteDatabaseS0.query("diagnostic_signals", zJ0 ? new String[]{"count", "sum"} : new String[]{"count"}, "app_id = ? AND signal_name = ? AND metadata = ?", strArr, null, null, null);
                try {
                    long j4 = 0;
                    if (cursorQuery.moveToFirst()) {
                        j3 = cursorQuery.getLong(0);
                        if (zJ0 && !cursorQuery.isNull(1)) {
                            j4 = cursorQuery.getLong(1);
                        }
                    } else {
                        j3 = -1;
                    }
                    cursorQuery.close();
                    if (j3 != -1) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("count", Long.valueOf(j3 + j));
                        xe8Var.getClass();
                        contentValues.put("last_increment_timestamp", Long.valueOf(System.currentTimeMillis()));
                        if (zJ0) {
                            contentValues.put("sum", Long.valueOf(j4 + j2));
                        }
                        if (sQLiteDatabaseS0.update("diagnostic_signals", contentValues, "app_id = ? AND signal_name = ? AND metadata = ?", strArr) == 0) {
                            f4l.m(k2lVar);
                            k2lVar.x.c(k2l.d0(str), str2, "Failed to update diagnostic signal count (got 0). appId, signalName");
                            return;
                        }
                        return;
                    }
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("signal_name", str2);
                    contentValues2.put("metadata", str3);
                    xe8Var.getClass();
                    contentValues2.put("last_increment_timestamp", Long.valueOf(System.currentTimeMillis()));
                    contentValues2.put("count", Long.valueOf(j));
                    if (zJ0) {
                        contentValues2.put("sum", Long.valueOf(j2));
                    }
                    if (sQLiteDatabaseS0.insertWithOnConflict("diagnostic_signals", null, contentValues2, 4) == -1) {
                        f4l.m(k2lVar);
                        k2lVar.x.c(k2l.d0(str), str2, "Failed to insert diagnostic signal (got -1). appId, signalName");
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
        } catch (SQLiteException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.d("Error storing diagnostic signal. appId, signalName", k2l.d0(str), str2, e);
        }
    }

    public final void L0(String str, lzk lzkVar) {
        ual.p(str);
        P();
        b0();
        J0(str, I0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", lzkVar.g());
        x0(contentValues);
    }

    public final lzk M0(String str) {
        ual.p(str);
        P();
        b0();
        return lzk.c(100, w0("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final tsk N0(String str, n6l n6lVar, String str2) throws Throwable {
        tsk tskVarY0 = y0("events", str, n6lVar.y());
        if (tskVarY0 != null) {
            long j = tskVarY0.e + 1;
            long j2 = tskVarY0.d + 1;
            return new tsk(tskVarY0.a, tskVarY0.b, tskVarY0.c + 1, j2, j, tskVarY0.f, tskVarY0.g, tskVarY0.h, tskVarY0.i, tskVarY0.j, tskVarY0.k);
        }
        f4l f4lVar = (f4l) this.q;
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.A.c(k2l.d0(str), f4lVar.B.a(str2), "Event aggregate wasn't created during raw event logging. appId, event");
        return new tsk(str, n6lVar.y(), 1L, 1L, 1L, n6lVar.A(), 0L, null, null, null, null);
    }

    public final boolean O0() {
        return ((f4l) this.q).q.getDatabasePath("google_app_measurement.db").exists();
    }

    public final void P0() {
        b0();
        S0().beginTransaction();
    }

    public final void Q0() {
        b0();
        S0().setTransactionSuccessful();
    }

    public final void R0() {
        b0();
        S0().endTransaction();
    }

    public final SQLiteDatabase S0() {
        P();
        try {
            return this.v.getWritableDatabase();
        } catch (SQLiteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.b("Error opening database", e);
            throw e;
        }
    }

    public final tsk T0(String str, String str2) {
        return y0("events", str, str2);
    }

    public final void U0(String str) {
        tsk tskVarY0;
        A0("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = S0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (tskVarY0 = y0("events", str, string)) != null) {
                            z0("events_snapshot", tskVarY0);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                k2l k2lVar = ((f4l) this.q).x;
                f4l.m(k2lVar);
                k2lVar.x.c(k2l.d0(str), e, "Error creating snapshot. appId");
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2 A[ADDED_TO_REGION] */
    public final void V0(String str) throws Throwable {
        boolean z2;
        tsk tskVarY0;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        tsk tskVarY1 = y0("events", str, "_f");
        tsk tskVarY2 = y0("events", str, "_v");
        A0("events", str);
        Cursor cursorQuery = null;
        boolean z3 = false;
        try {
            cursorQuery = S0().query("events_snapshot", (String[]) arrayList.toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                boolean z4 = false;
                z2 = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (cursorQuery.getLong(1) >= 1) {
                            if ("_f".equals(string)) {
                                z4 = true;
                            } else if ("_v".equals(string)) {
                                z2 = true;
                            }
                        }
                        if (string != null && (tskVarY0 = y0("events_snapshot", str, string)) != null) {
                            z0("events", tskVarY0);
                        }
                    } catch (SQLiteException e) {
                        e = e;
                        z3 = z4;
                        try {
                            k2l k2lVar = ((f4l) this.q).x;
                            f4l.m(k2lVar);
                            k2lVar.x.c(k2l.d0(str), e, "Error querying snapshot. appId");
                            z4 = z3;
                        } catch (Throwable th) {
                            th = th;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (z3 && tskVarY1 != null) {
                                z0("events", tskVarY1);
                            } else if (!z2 && tskVarY2 != null) {
                                z0("events", tskVarY2);
                            }
                            A0("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z3 = z4;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (z3) {
                            if (!z2) {
                                z0("events", tskVarY2);
                            }
                        } else if (!z2) {
                            z0("events", tskVarY2);
                        }
                        A0("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (!z4 && tskVarY1 != null) {
                    z0("events", tskVarY1);
                } else if (!z2 && tskVarY2 != null) {
                    z0("events", tskVarY2);
                }
            } else {
                cursorQuery.close();
                if (tskVarY1 != null) {
                    z0("events", tskVarY1);
                } else if (tskVarY2 != null) {
                    z0("events", tskVarY2);
                }
            }
        } catch (SQLiteException e2) {
            e = e2;
            z2 = false;
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
        }
        A0("events_snapshot", str);
    }

    public final void W0(String str, String str2) {
        ual.m(str);
        ual.m(str2);
        P();
        b0();
        try {
            S0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            f4l f4lVar = (f4l) this.q;
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.d("Error deleting user property. appId", k2l.d0(str), f4lVar.B.c(str2), e);
        }
    }

    public final boolean X0(ccl cclVar) {
        f4l f4lVar = (f4l) this.q;
        String str = cclVar.b;
        P();
        b0();
        String str2 = cclVar.a;
        String str3 = cclVar.c;
        if (Y0(str2, str3) == null) {
            if (gcl.e1(str3)) {
                if (u0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str2}) >= Math.max(Math.min(f4lVar.v.h0(str2, z0l.f0), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3)) {
                long jU0 = u0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str2, str});
                zrk zrkVar = f4lVar.v;
                if (jU0 >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str2);
        contentValues.put("origin", str);
        contentValues.put("name", str3);
        contentValues.put("set_timestamp", Long.valueOf(cclVar.d));
        t0(contentValues, cclVar.e);
        try {
            if (S0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.b("Failed to insert/update user property (got -1). appId", k2l.d0(str2));
            return true;
        } catch (SQLiteException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.c(k2l.d0(str2), e, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:39:? A[SYNTHETIC] */
    public final ccl Y0(String str, String str2) throws Throwable {
        Throwable th;
        String str3;
        String str4;
        SQLiteException sQLiteException;
        Cursor cursorQuery;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        ual.m(str2);
        P();
        b0();
        Cursor cursor = null;
        try {
            cursorQuery = S0().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        Object objQ0 = q0(cursorQuery, 1);
                        if (objQ0 != null) {
                            str3 = str;
                            str4 = str2;
                            try {
                                ccl cclVar = new ccl(str3, cursorQuery.getString(2), str4, j, objQ0);
                                if (cursorQuery.moveToNext()) {
                                    k2l k2lVar = f4lVar.x;
                                    f4l.m(k2lVar);
                                    k2lVar.x.b("Got multiple records for user property, expected one. appId", k2l.d0(str3));
                                }
                                cursorQuery.close();
                                return cclVar;
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteException = e;
                                k2l k2lVar2 = f4lVar.x;
                                f4l.m(k2lVar2);
                                k2lVar2.x.d("Error querying user property. appId", k2l.d0(str3), f4lVar.B.c(str4), sQLiteException);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return null;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                str3 = str;
                str4 = str2;
            }
        } catch (SQLiteException e3) {
            str3 = str;
            str4 = str2;
            sQLiteException = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    public final List Z0(String str) {
        String str2;
        SQLiteException sQLiteException;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        P();
        b0();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                zrk zrkVar = f4lVar.v;
                cursorQuery = S0().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    while (true) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str3 = string2;
                        long j = cursorQuery.getLong(2);
                        Object objQ0 = q0(cursorQuery, 3);
                        if (objQ0 == null) {
                            try {
                                k2l k2lVar = f4lVar.x;
                                f4l.m(k2lVar);
                                k2lVar.x.b("Read invalid user property value, ignoring it. appId", k2l.d0(str));
                                str2 = str;
                            } catch (SQLiteException e) {
                                sQLiteException = e;
                                str2 = str;
                                k2l k2lVar2 = f4lVar.x;
                                f4l.m(k2lVar2);
                                k2lVar2.x.c(k2l.d0(str2), sQLiteException, "Error querying user properties. appId");
                                arrayList = Collections.EMPTY_LIST;
                            }
                        } else {
                            str2 = str;
                            arrayList.add(new ccl(str2, str3, string, j, objQ0));
                        }
                        try {
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            str = str2;
                        } catch (SQLiteException e2) {
                            e = e2;
                            sQLiteException = e;
                            k2l k2lVar3 = f4lVar.x;
                            f4l.m(k2lVar3);
                            k2lVar3.x.c(k2l.d0(str2), sQLiteException, "Error querying user properties. appId");
                            arrayList = Collections.EMPTY_LIST;
                        }
                    }
                }
            } catch (SQLiteException e3) {
                e = e3;
                str2 = str;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    /* JADX WARN: Code duplicated, block: B:42:0x011e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    public final List a1(String str, String str2, String str3) throws Throwable {
        Cursor cursor;
        String str4;
        Cursor cursorQuery;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        P();
        b0();
        ?? arrayList = new ArrayList();
        try {
            ArrayList arrayList2 = new ArrayList(3);
            String str5 = str;
            arrayList2.add(str5);
            StringBuilder sb = new StringBuilder("app_id=?");
            if (!TextUtils.isEmpty(str2)) {
                arrayList2.add(str2);
                sb.append(" and origin=?");
            }
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1);
                sb2.append(str3);
                sb2.append('*');
                arrayList2.add(sb2.toString());
                sb.append(" and name glob ?");
            }
            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String string = sb.toString();
            zrk zrkVar = f4lVar.v;
            k2l k2lVar = f4lVar.x;
            cursorQuery = S0().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string, strArr, null, null, "rowid", "1001");
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        str4 = str2;
                        while (true) {
                            try {
                                if (arrayList.size() < 1000) {
                                    String string2 = cursorQuery.getString(0);
                                    long j = cursorQuery.getLong(1);
                                    Object objQ0 = q0(cursorQuery, 2);
                                    String string3 = cursorQuery.getString(3);
                                    if (objQ0 == null) {
                                        try {
                                            f4l.m(k2lVar);
                                            k2lVar.x.d("(2)Read invalid user property value, ignoring it", k2l.d0(str5), string3, str3);
                                        } catch (SQLiteException e) {
                                            e = e;
                                            cursor = cursorQuery;
                                            str4 = string3;
                                            try {
                                                k2l k2lVar2 = f4lVar.x;
                                                f4l.m(k2lVar2);
                                                k2lVar2.x.d("(2)Error querying user properties", k2l.d0(str), str4, e);
                                                arrayList = Collections.EMPTY_LIST;
                                                cursorQuery = cursor;
                                            } catch (Throwable th) {
                                                th = th;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    } else {
                                        arrayList.add(new ccl(str5, string3, string2, j, objQ0));
                                    }
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    str5 = str;
                                    str4 = string3;
                                } else {
                                    f4l.m(k2lVar);
                                    k2lVar.x.b("Read more than the max allowed user properties, ignoring excess", 1000);
                                    break;
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                cursor = cursorQuery;
                                k2l k2lVar3 = f4lVar.x;
                                f4l.m(k2lVar3);
                                k2lVar3.x.d("(2)Error querying user properties", k2l.d0(str), str4, e);
                                arrayList = Collections.EMPTY_LIST;
                                cursorQuery = cursor;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return arrayList;
                            }
                        }
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    str4 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            str4 = str2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public final boolean b1(dpk dpkVar) {
        f4l f4lVar = (f4l) this.q;
        P();
        b0();
        String str = dpkVar.q;
        ual.p(str);
        if (Y0(str, dpkVar.u.t) == null) {
            long jU0 = u0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            zrk zrkVar = f4lVar.v;
            if (jU0 >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", dpkVar.t);
        contentValues.put("name", dpkVar.u.t);
        Object objD = dpkVar.u.d();
        ual.p(objD);
        t0(contentValues, objD);
        contentValues.put("active", Boolean.valueOf(dpkVar.w));
        contentValues.put("trigger_event_name", dpkVar.x);
        contentValues.put("trigger_timeout", Long.valueOf(dpkVar.z));
        itk itkVar = dpkVar.y;
        gcl gclVar = f4lVar.A;
        k2l k2lVar = f4lVar.x;
        f4l.k(gclVar);
        contentValues.put("timed_out_event", gcl.L0(itkVar));
        contentValues.put("creation_timestamp", Long.valueOf(dpkVar.v));
        f4l.k(gclVar);
        contentValues.put("triggered_event", gcl.L0(dpkVar.A));
        contentValues.put("triggered_timestamp", Long.valueOf(dpkVar.u.u));
        contentValues.put("time_to_live", Long.valueOf(dpkVar.B));
        contentValues.put("expired_event", gcl.L0(dpkVar.C));
        try {
            if (S0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            f4l.m(k2lVar);
            k2lVar.x.b("Failed to insert/update conditional user property (got -1)", k2l.d0(str));
            return true;
        } catch (SQLiteException e) {
            f4l.m(k2lVar);
            k2lVar.x.c(k2l.d0(str), e, "Error storing conditional user property");
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0105  */
    public final dpk c1(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        ual.m(str2);
        P();
        b0();
        Cursor cursor = null;
        try {
            cursorQuery = S0().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        String str4 = string;
                        Object objQ0 = q0(cursorQuery, 1);
                        boolean z2 = cursorQuery.getInt(2) != 0;
                        String string2 = cursorQuery.getString(3);
                        long j = cursorQuery.getLong(4);
                        ybl yblVarA0 = a0();
                        byte[] blob = cursorQuery.getBlob(5);
                        Parcelable.Creator<itk> creator = itk.CREATOR;
                        itk itkVar = (itk) yblVarA0.D0(blob, creator);
                        long j2 = cursorQuery.getLong(6);
                        itk itkVar2 = (itk) a0().D0(cursorQuery.getBlob(7), creator);
                        long j3 = cursorQuery.getLong(8);
                        long j4 = cursorQuery.getLong(9);
                        itk itkVar3 = (itk) a0().D0(cursorQuery.getBlob(10), creator);
                        str3 = str2;
                        try {
                            dpk dpkVar = new dpk(str, str4, new acl(j3, objQ0, str3, str4), j2, z2, string2, itkVar, j, itkVar2, j4, itkVar3);
                            if (cursorQuery.moveToNext()) {
                                k2l k2lVar = f4lVar.x;
                                f4l.m(k2lVar);
                                k2lVar.x.c(k2l.d0(str), f4lVar.B.c(str3), "Got multiple records for conditional property, expected one");
                            }
                            cursorQuery.close();
                            return dpkVar;
                        } catch (SQLiteException e) {
                            e = e;
                            k2l k2lVar2 = f4lVar.x;
                            f4l.m(k2lVar2);
                            k2lVar2.x.d("Error querying conditional property", k2l.d0(str), f4lVar.B.c(str3), e);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    str3 = str2;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    @Override // defpackage.bbl
    public final void d0() {
        n0l n0lVar = ((f4l) this.q).y;
        f4l.m(n0lVar);
        n0lVar.j0(new m70((Object) this, (byte) 14));
    }

    public final void d1(String str, String str2) {
        ual.m(str);
        ual.m(str2);
        P();
        b0();
        try {
            S0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            f4l f4lVar = (f4l) this.q;
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.d("Error deleting conditional property", k2l.d0(str), f4lVar.B.c(str2), e);
        }
    }

    public final void e0(String str, boolean z2) {
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        P();
        b0();
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_app_in_background", Boolean.valueOf(z2));
        try {
            if (S0().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.x.b("Failed to update background status (got -1). appId", k2l.d0(str));
            }
        } catch (SQLiteException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.c(k2l.d0(str), e, "Error updating app background status. appId");
        }
    }

    public final List e1(String str, String str2, String str3) {
        ual.m(str);
        P();
        b0();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return f1(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final void f0(f0l f0lVar, boolean z2) {
        f4l f4lVar = (f4l) this.q;
        f4l f4lVar2 = f0lVar.a;
        P();
        b0();
        String strH = f0lVar.H();
        ual.p(strH);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strH);
        kzk kzkVar = kzk.u;
        sbl sblVar = this.t;
        if (z2) {
            contentValues.put("app_instance_id", (String) null);
        } else if (sblVar.a(strH).i(kzkVar)) {
            contentValues.put("app_instance_id", f0lVar.I());
        }
        contentValues.put("gmp_app_id", f0lVar.K());
        if (sblVar.a(strH).i(kzk.t)) {
            n0l n0lVar = f4lVar2.y;
            f4l.m(n0lVar);
            n0lVar.P();
            contentValues.put("resettable_device_id_hash", f0lVar.e);
        }
        n0l n0lVar2 = f4lVar2.y;
        f4l.m(n0lVar2);
        n0lVar2.P();
        contentValues.put("last_bundle_index", Long.valueOf(f0lVar.g));
        n0l n0lVar3 = f4lVar2.y;
        f4l.m(n0lVar3);
        n0lVar3.P();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(f0lVar.h));
        n0l n0lVar4 = f4lVar2.y;
        f4l.m(n0lVar4);
        n0lVar4.P();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(f0lVar.i));
        contentValues.put("app_version", f0lVar.R());
        n0l n0lVar5 = f4lVar2.y;
        f4l.m(n0lVar5);
        n0lVar5.P();
        contentValues.put("app_store", f0lVar.l);
        n0l n0lVar6 = f4lVar2.y;
        f4l.m(n0lVar6);
        n0lVar6.P();
        contentValues.put("gmp_version", Long.valueOf(f0lVar.m));
        n0l n0lVar7 = f4lVar2.y;
        f4l.m(n0lVar7);
        n0lVar7.P();
        contentValues.put("dev_cert_hash", Long.valueOf(f0lVar.n));
        n0l n0lVar8 = f4lVar2.y;
        f4l.m(n0lVar8);
        n0lVar8.P();
        contentValues.put("measurement_enabled", Boolean.valueOf(f0lVar.o));
        n0l n0lVar9 = f4lVar2.y;
        n0l n0lVar10 = f4lVar2.y;
        f4l.m(n0lVar9);
        n0lVar9.P();
        contentValues.put("day", Long.valueOf(f0lVar.N));
        f4l.m(n0lVar10);
        n0lVar10.P();
        contentValues.put("daily_public_events_count", Long.valueOf(f0lVar.O));
        f4l.m(n0lVar10);
        n0lVar10.P();
        contentValues.put("daily_events_count", Long.valueOf(f0lVar.P));
        f4l.m(n0lVar10);
        n0lVar10.P();
        contentValues.put("daily_conversions_count", Long.valueOf(f0lVar.Q));
        n0l n0lVar11 = f4lVar2.y;
        f4l.m(n0lVar11);
        n0lVar11.P();
        contentValues.put("config_fetched_time", Long.valueOf(f0lVar.V));
        n0l n0lVar12 = f4lVar2.y;
        f4l.m(n0lVar12);
        n0lVar12.P();
        contentValues.put("failed_config_fetch_time", Long.valueOf(f0lVar.W));
        contentValues.put("app_version_int", Long.valueOf(f0lVar.T()));
        contentValues.put("firebase_instance_id", f0lVar.N());
        f4l.m(n0lVar10);
        n0lVar10.P();
        contentValues.put("daily_error_events_count", Long.valueOf(f0lVar.R));
        f4l.m(n0lVar10);
        n0lVar10.P();
        contentValues.put("daily_realtime_events_count", Long.valueOf(f0lVar.S));
        f4l.m(n0lVar10);
        n0lVar10.P();
        contentValues.put("health_monitor_sample", f0lVar.T);
        contentValues.put("android_id", (Long) 0L);
        n0l n0lVar13 = f4lVar2.y;
        f4l.m(n0lVar13);
        n0lVar13.P();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(f0lVar.p));
        contentValues.put("dynamite_version", Long.valueOf(f0lVar.b()));
        if (sblVar.a(strH).i(kzkVar)) {
            n0l n0lVar14 = f4lVar2.y;
            f4l.m(n0lVar14);
            n0lVar14.P();
            contentValues.put("session_stitching_token", f0lVar.t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(f0lVar.C()));
        n0l n0lVar15 = f4lVar2.y;
        f4l.m(n0lVar15);
        n0lVar15.P();
        contentValues.put("target_os_version", Long.valueOf(f0lVar.v));
        n0l n0lVar16 = f4lVar2.y;
        f4l.m(n0lVar16);
        n0lVar16.P();
        contentValues.put("session_stitching_token_hash", Long.valueOf(f0lVar.w));
        krk.t.get();
        zrk zrkVar = f4lVar.v;
        k2l k2lVar = f4lVar.x;
        if (zrkVar.j0(strH, z0l.M0)) {
            n0l n0lVar17 = f4lVar2.y;
            f4l.m(n0lVar17);
            n0lVar17.P();
            contentValues.put("ad_services_version", Integer.valueOf(f0lVar.x));
            n0l n0lVar18 = f4lVar2.y;
            f4l.m(n0lVar18);
            n0lVar18.P();
            contentValues.put("attribution_eligibility_status", Long.valueOf(f0lVar.B));
        }
        n0l n0lVar19 = f4lVar2.y;
        f4l.m(n0lVar19);
        n0lVar19.P();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(f0lVar.y));
        contentValues.put("npa_metadata_value", f0lVar.A());
        n0l n0lVar20 = f4lVar2.y;
        f4l.m(n0lVar20);
        n0lVar20.P();
        contentValues.put("bundle_delivery_index", Long.valueOf(f0lVar.F));
        contentValues.put("sgtm_preview_key", f0lVar.G());
        f4l.m(n0lVar10);
        n0lVar10.P();
        contentValues.put("dma_consent_state", Integer.valueOf(f0lVar.D));
        f4l.m(n0lVar10);
        n0lVar10.P();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(f0lVar.E));
        contentValues.put("serialized_npa_metadata", f0lVar.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(f0lVar.t()));
        n0l n0lVar21 = f4lVar2.y;
        f4l.m(n0lVar21);
        n0lVar21.P();
        ArrayList arrayList = f0lVar.s;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                f4l.m(k2lVar);
                k2lVar.A.b("Safelisted events should not be an empty list. appId", strH);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (zrkVar.j0(null, z0l.J0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        n0l n0lVar22 = f4lVar2.y;
        f4l.m(n0lVar22);
        n0lVar22.P();
        contentValues.put("unmatched_pfo", f0lVar.z);
        n0l n0lVar23 = f4lVar2.y;
        f4l.m(n0lVar23);
        n0lVar23.P();
        contentValues.put("unmatched_uwa", f0lVar.A);
        n0l n0lVar24 = f4lVar2.y;
        f4l.m(n0lVar24);
        n0lVar24.P();
        contentValues.put("ad_campaign_info", f0lVar.H);
        if (zrkVar.j0(strH, z0l.Q0)) {
            n0l n0lVar25 = f4lVar2.y;
            f4l.m(n0lVar25);
            n0lVar25.P();
            contentValues.put("last_diagnostics_signal_upload_timestamp", Long.valueOf(f0lVar.J));
        }
        if (zrkVar.j0(strH, z0l.f1)) {
            n0l n0lVar26 = f4lVar2.y;
            f4l.m(n0lVar26);
            n0lVar26.P();
            contentValues.put("last_session_checkpoint_timestamp", Long.valueOf(f0lVar.K));
            n0l n0lVar27 = f4lVar2.y;
            f4l.m(n0lVar27);
            n0lVar27.P();
            contentValues.put("is_app_in_background", Boolean.valueOf(f0lVar.L));
            n0l n0lVar28 = f4lVar2.y;
            f4l.m(n0lVar28);
            n0lVar28.P();
            contentValues.put("session_timeout_millis", Long.valueOf(f0lVar.M));
        }
        try {
            SQLiteDatabase sQLiteDatabaseS0 = S0();
            if (sQLiteDatabaseS0.update("apps", contentValues, "app_id = ?", new String[]{strH}) == 0 && sQLiteDatabaseS0.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                f4l.m(k2lVar);
                k2lVar.x.b("Failed to insert/update app (got -1). appId", k2l.d0(strH));
            }
        } catch (SQLiteException e) {
            f4l.m(k2lVar);
            k2lVar.x.c(k2l.d0(strH), e, "Error storing app. appId");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    public final List f1(String str, String[] strArr) {
        f4l f4lVar = (f4l) this.q;
        P();
        b0();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                zrk zrkVar = f4lVar.v;
                cursorQuery = S0().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (cursorQuery.moveToFirst()) {
                    do {
                        if (arrayList.size() >= 1000) {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.x.b("Read more than the max allowed conditional properties, ignoring extra", 1000);
                            break;
                        }
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        String string3 = cursorQuery.getString(2);
                        Object objQ0 = q0(cursorQuery, 3);
                        boolean z2 = cursorQuery.getInt(4) != 0;
                        String string4 = cursorQuery.getString(5);
                        long j = cursorQuery.getLong(6);
                        ybl yblVarA0 = a0();
                        byte[] blob = cursorQuery.getBlob(7);
                        Parcelable.Creator<itk> creator = itk.CREATOR;
                        itk itkVar = (itk) yblVarA0.D0(blob, creator);
                        arrayList.add(new dpk(string, string2, new acl(cursorQuery.getLong(10), objQ0, string3, string2), cursorQuery.getLong(8), z2, string4, itkVar, j, (itk) a0().D0(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (itk) a0().D0(cursorQuery.getBlob(12), creator)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.x.b("Error querying conditional user property value", e);
                arrayList = Collections.EMPTY_LIST;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0166 A[DONT_GENERATE] */
    public final szk g0(long j, String str, long j2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        szk szkVar;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        P();
        b0();
        String[] strArr = {str};
        Cursor cursorQuery = null;
        long j15 = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseS0 = S0();
                cursorQuery = sQLiteDatabaseS0.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) == j) {
                        j3 = cursorQuery.getLong(1);
                        try {
                            j10 = cursorQuery.getLong(2);
                            try {
                                j11 = cursorQuery.getLong(3);
                                try {
                                    j12 = cursorQuery.getLong(4);
                                    try {
                                        j13 = cursorQuery.getLong(5);
                                        try {
                                            j15 = cursorQuery.getLong(6);
                                            j14 = cursorQuery.getLong(7);
                                            j9 = j15;
                                            j15 = j3;
                                        } catch (SQLiteException e) {
                                            e = e;
                                            j7 = j15;
                                            j8 = j10;
                                            j4 = j11;
                                            j5 = j12;
                                            j6 = j13;
                                            k2l k2lVar = f4lVar.x;
                                            f4l.m(k2lVar);
                                            k2lVar.x.c(k2l.d0(str), e, "Error updating daily counts. appId");
                                            szkVar = new szk(j8, j3, j4, j5, j6, j7);
                                            return szkVar;
                                        }
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        j7 = 0;
                                        j8 = j10;
                                        j4 = j11;
                                        j5 = j12;
                                        j6 = 0;
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    j6 = 0;
                                    j7 = 0;
                                    j8 = j10;
                                    j4 = j11;
                                    j5 = 0;
                                }
                            } catch (SQLiteException e4) {
                                e = e4;
                                j5 = 0;
                                j6 = 0;
                                j7 = 0;
                                j8 = j10;
                                j4 = 0;
                            }
                        } catch (SQLiteException e5) {
                            e = e5;
                            j4 = 0;
                            j5 = j4;
                            j6 = j5;
                            j7 = j6;
                            j8 = j7;
                            k2l k2lVar2 = f4lVar.x;
                            f4l.m(k2lVar2);
                            k2lVar2.x.c(k2l.d0(str), e, "Error updating daily counts. appId");
                            szkVar = new szk(j8, j3, j4, j5, j6, j7);
                            return szkVar;
                        }
                    } else {
                        j9 = 0;
                        j10 = 0;
                        j11 = 0;
                        j12 = 0;
                        j13 = 0;
                        j14 = 0;
                    }
                    if (z2) {
                        j15 += j2;
                    }
                    long j16 = j15;
                    if (z3) {
                        j10 += j2;
                    }
                    long j17 = j10;
                    if (z4) {
                        j11 += j2;
                    }
                    long j18 = j11;
                    if (z5) {
                        j12 += j2;
                    }
                    long j19 = j12;
                    if (z6) {
                        j13 += j2;
                    }
                    long j20 = j13;
                    if (z7) {
                        j9 += j2;
                    }
                    long j21 = j9;
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("day", Long.valueOf(j));
                        contentValues.put("daily_public_events_count", Long.valueOf(j17));
                        contentValues.put("daily_events_count", Long.valueOf(j16));
                        contentValues.put("daily_conversions_count", Long.valueOf(j18));
                        contentValues.put("daily_error_events_count", Long.valueOf(j19));
                        contentValues.put("daily_realtime_events_count", Long.valueOf(j20));
                        contentValues.put("daily_realtime_dcu_count", Long.valueOf(j21));
                        contentValues.put("daily_registered_triggers_count", Long.valueOf(j14));
                        sQLiteDatabaseS0.update("apps", contentValues, "app_id=?", strArr);
                        szkVar = new szk(j17, j16, j18, j19, j20, j21);
                    } catch (SQLiteException e6) {
                        e = e6;
                        j8 = j17;
                        j3 = j16;
                        j4 = j18;
                        j5 = j19;
                        j6 = j20;
                        j7 = j21;
                        k2l k2lVar3 = f4lVar.x;
                        f4l.m(k2lVar3);
                        k2lVar3.x.c(k2l.d0(str), e, "Error updating daily counts. appId");
                        szkVar = new szk(j8, j3, j4, j5, j6, j7);
                    }
                } else {
                    k2l k2lVar4 = f4lVar.x;
                    f4l.m(k2lVar4);
                    k2lVar4.A.b("Not updating daily counts, app is not known. appId", k2l.d0(str));
                    szkVar = szk.g;
                }
            } catch (SQLiteException e7) {
                e = e7;
                j3 = 0;
                j4 = 0;
            }
            return szkVar;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x043e  */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x043b: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:1084), block:B:141:0x043b */
    public final f0l g1(String str) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        Boolean boolValueOf;
        String string;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        P();
        b0();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = S0().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info", "client_upload_eligibility", "last_diagnostics_signal_upload_timestamp", "last_session_checkpoint_timestamp", "is_app_in_background", "session_timeout_millis"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        sbl sblVar = this.t;
                        f0l f0lVar = new f0l(sblVar.E, str);
                        f4l f4lVar2 = f0lVar.a;
                        lzk lzkVarA = sblVar.a(str);
                        kzk kzkVar = kzk.u;
                        if (lzkVarA.i(kzkVar)) {
                            f0lVar.J(cursorQuery.getString(0));
                        }
                        f0lVar.L(cursorQuery.getString(1));
                        if (sblVar.a(str).i(kzk.t)) {
                            f0lVar.M(cursorQuery.getString(2));
                        }
                        f0lVar.e(cursorQuery.getLong(3));
                        f0lVar.P(cursorQuery.getLong(4));
                        f0lVar.Q(cursorQuery.getLong(5));
                        f0lVar.S(cursorQuery.getString(6));
                        f0lVar.V(cursorQuery.getString(7));
                        f0lVar.W(cursorQuery.getLong(8));
                        f0lVar.a(cursorQuery.getLong(9));
                        f0lVar.d(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                        f0lVar.i(cursorQuery.getLong(11));
                        f0lVar.j(cursorQuery.getLong(12));
                        f0lVar.k(cursorQuery.getLong(13));
                        f0lVar.l(cursorQuery.getLong(14));
                        f0lVar.f(cursorQuery.getLong(15));
                        f0lVar.g(cursorQuery.getLong(16));
                        f0lVar.U(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                        f0lVar.O(cursorQuery.getString(18));
                        f0lVar.n(cursorQuery.getLong(19));
                        f0lVar.m(cursorQuery.getLong(20));
                        f0lVar.z(cursorQuery.getString(21));
                        boolean z2 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                        n0l n0lVar = f4lVar2.y;
                        f4l.m(n0lVar);
                        n0lVar.P();
                        f0lVar.U |= f0lVar.p != z2;
                        f0lVar.p = z2;
                        f0lVar.c(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                        if (!cursorQuery.isNull(26)) {
                            f0lVar.B(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                        }
                        if (sblVar.a(str).i(kzkVar)) {
                            String string2 = cursorQuery.getString(28);
                            n0l n0lVar2 = f4lVar2.y;
                            f4l.m(n0lVar2);
                            n0lVar2.P();
                            f0lVar.U |= !Objects.equals(f0lVar.t, string2);
                            f0lVar.t = string2;
                        }
                        boolean z3 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                        n0l n0lVar3 = f4lVar2.y;
                        f4l.m(n0lVar3);
                        n0lVar3.P();
                        f0lVar.U |= f0lVar.u != z3;
                        f0lVar.u = z3;
                        f0lVar.r(cursorQuery.getLong(39));
                        String string3 = cursorQuery.getString(36);
                        n0l n0lVar4 = f4lVar2.y;
                        f4l.m(n0lVar4);
                        n0lVar4.P();
                        f0lVar.U |= f0lVar.C != string3;
                        f0lVar.C = string3;
                        f0lVar.D(cursorQuery.getLong(30));
                        f0lVar.E(cursorQuery.getLong(31));
                        krk.t.get();
                        zrk zrkVar = f4lVar.v;
                        if (zrkVar.j0(str, z0l.M0)) {
                            int i = cursorQuery.getInt(32);
                            n0l n0lVar5 = f4lVar2.y;
                            f4l.m(n0lVar5);
                            n0lVar5.P();
                            f0lVar.U |= f0lVar.x != i;
                            f0lVar.x = i;
                            f0lVar.F(cursorQuery.getLong(35));
                        }
                        boolean z4 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                        n0l n0lVar6 = f4lVar2.y;
                        f4l.m(n0lVar6);
                        n0lVar6.P();
                        f0lVar.U |= f0lVar.y != z4;
                        f0lVar.y = z4;
                        if (cursorQuery.isNull(34)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                        }
                        n0l n0lVar7 = f4lVar2.y;
                        f4l.m(n0lVar7);
                        n0lVar7.P();
                        f0lVar.U |= !Objects.equals(f0lVar.q, boolValueOf);
                        f0lVar.q = boolValueOf;
                        f0lVar.p(cursorQuery.getInt(37));
                        f0lVar.q(cursorQuery.getInt(38));
                        if (cursorQuery.isNull(40)) {
                            string = "";
                        } else {
                            string = cursorQuery.getString(40);
                            ual.p(string);
                        }
                        n0l n0lVar8 = f4lVar2.y;
                        f4l.m(n0lVar8);
                        n0lVar8.P();
                        f0lVar.U |= f0lVar.G != string;
                        f0lVar.G = string;
                        if (!cursorQuery.isNull(41)) {
                            Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                            n0l n0lVar9 = f4lVar2.y;
                            f4l.m(n0lVar9);
                            n0lVar9.P();
                            f0lVar.U |= !Objects.equals(f0lVar.z, lValueOf);
                            f0lVar.z = lValueOf;
                        }
                        if (!cursorQuery.isNull(42)) {
                            Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                            n0l n0lVar10 = f4lVar2.y;
                            f4l.m(n0lVar10);
                            n0lVar10.P();
                            f0lVar.U |= !Objects.equals(f0lVar.A, lValueOf2);
                            f0lVar.A = lValueOf2;
                        }
                        byte[] blob = cursorQuery.getBlob(43);
                        n0l n0lVar11 = f4lVar2.y;
                        f4l.m(n0lVar11);
                        n0lVar11.P();
                        f0lVar.U |= f0lVar.H != blob;
                        f0lVar.H = blob;
                        if (!cursorQuery.isNull(44)) {
                            int i2 = cursorQuery.getInt(44);
                            n0l n0lVar12 = f4lVar2.y;
                            f4l.m(n0lVar12);
                            n0lVar12.P();
                            f0lVar.U |= f0lVar.I != i2;
                            f0lVar.I = i2;
                        }
                        if (zrkVar.j0(str, z0l.Q0) && !cursorQuery.isNull(45)) {
                            f0lVar.u(cursorQuery.getLong(45));
                        }
                        if (zrkVar.j0(str, z0l.f1)) {
                            if (!cursorQuery.isNull(46)) {
                                f0lVar.v(cursorQuery.getLong(46));
                            }
                            if (!cursorQuery.isNull(47)) {
                                f0lVar.w(cursorQuery.getInt(47) != 0);
                            }
                            if (!cursorQuery.isNull(48)) {
                                f0lVar.x(cursorQuery.getLong(48));
                            }
                        }
                        n0l n0lVar13 = f4lVar2.y;
                        f4l.m(n0lVar13);
                        n0lVar13.P();
                        f0lVar.U = false;
                        if (cursorQuery.moveToNext()) {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.x.b("Got multiple records for app, expected one. appId", k2l.d0(str));
                        }
                        cursorQuery.close();
                        return f0lVar;
                    }
                } catch (SQLiteException e) {
                    e = e;
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.c(k2l.d0(str), e, "Error querying app. appId");
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final qzk h0(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        P();
        b0();
        ?? r2 = 0;
        try {
            try {
                cursorQuery = S0().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        byte b = 0;
                        byte[] blob = cursorQuery.getBlob(0);
                        String string = cursorQuery.getString(1);
                        String string2 = cursorQuery.getString(2);
                        if (cursorQuery.moveToNext()) {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.x.b("Got multiple records for app config, expected one. appId", k2l.d0(str));
                        }
                        if (blob != null) {
                            qzk qzkVar = new qzk(blob, string, string2, b);
                            cursorQuery.close();
                            return qzkVar;
                        }
                    }
                } catch (SQLiteException e) {
                    e = e;
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.c(k2l.d0(str), e, "Error querying remote config. appId");
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = this;
                if (r2 != 0) {
                    throw th;
                }
                r2.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r2 != 0) {
                throw th;
            }
            r2.close();
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0276 A[Catch: all -> 0x02b8, SQLiteException -> 0x02bb, LOOP:1: B:98:0x0270->B:100:0x0276, LOOP_END, TryCatch #14 {SQLiteException -> 0x02bb, all -> 0x02b8, blocks: (B:91:0x022e, B:97:0x0268, B:98:0x0270, B:100:0x0276, B:101:0x02ae), top: B:180:0x022e }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:120:0x0301  */
    /* JADX WARN: Code duplicated, block: B:126:0x030c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0376  */
    /* JADX WARN: Code duplicated, block: B:145:0x0390 A[LOOP:2: B:143:0x038a->B:145:0x0390, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x0424  */
    /* JADX WARN: Code duplicated, block: B:152:0x043a A[Catch: SQLiteException -> 0x0447, TRY_LEAVE, TryCatch #11 {SQLiteException -> 0x0447, blocks: (B:150:0x042d, B:152:0x043a), top: B:165:0x042d }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0445  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd A[LOOP:5: B:84:0x01c7->B:86:0x01cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x0227  */
    /* JADX WARN: Code duplicated, block: B:95:0x0249 A[Catch: SQLiteException -> 0x02b6, all -> 0x02fe, LOOP:0: B:93:0x0243->B:95:0x0249, LOOP_END, TryCatch #4 {SQLiteException -> 0x02b6, blocks: (B:92:0x023c, B:93:0x0243, B:95:0x0249, B:96:0x0265), top: B:161:0x023c }] */
    public final long i0(String str, g7l g7lVar, String str2, Map map, g2l g2lVar, Long l) throws Throwable {
        f4l f4lVar;
        String str3;
        String str4;
        String str5;
        ArrayList arrayList;
        ContentValues contentValues;
        k2l k2lVar;
        long jInsert;
        int iDelete;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        zrk zrkVar;
        Cursor cursor2;
        int i;
        zrk zrkVar2;
        String str6;
        k2l k2lVar2;
        Cursor cursorQuery;
        String str7;
        int iH0;
        SQLiteDatabase sQLiteDatabaseS0;
        Cursor cursorRawQuery;
        long j;
        int iDelete2;
        ArrayList arrayList2;
        long jA0;
        int iH1;
        int i2;
        P();
        b0();
        ual.p(g7lVar);
        ual.m(str);
        f4l f4lVar2 = (f4l) this.q;
        P();
        b0();
        String str8 = "measurement_batch";
        String str9 = "app_id";
        String str10 = "upload_queue";
        if (O0()) {
            sbl sblVar = this.t;
            long jA = sblVar.A.x.a();
            xe8 xe8Var = f4lVar2.C;
            zrk zrkVar3 = f4lVar2.v;
            k2l k2lVar3 = f4lVar2.x;
            xe8Var.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) z0l.W.a(null)).longValue()) {
                sblVar.A.x.b(jElapsedRealtime);
                if (zrkVar3.j0(null, z0l.a1) && zrkVar3.j0(null, z0l.Q0)) {
                    P();
                    b0();
                    String str11 = ",";
                    String str12 = "rowid in (";
                    if (O0()) {
                        HashMap map2 = new HashMap();
                        SQLiteDatabase sQLiteDatabaseS1 = S0();
                        sQLiteDatabaseS1.beginTransaction();
                        try {
                            String strC0 = C0();
                            int iDelete3 = 0;
                            while (true) {
                                try {
                                    ArrayList arrayList3 = new ArrayList();
                                    i = iDelete3;
                                    try {
                                        cursorQuery = sQLiteDatabaseS1.query("upload_queue", new String[]{"rowid", "app_id", "measurement_batch"}, strC0, null, null, null, "rowid ASC", String.valueOf(((Integer) z0l.E.a(null)).intValue()));
                                        zrkVar = zrkVar3;
                                        sQLiteDatabase = sQLiteDatabaseS1;
                                        try {
                                            try {
                                                if (!cursorQuery.moveToFirst()) {
                                                    f4lVar = f4lVar2;
                                                    cursor = null;
                                                    cursorQuery.close();
                                                    break;
                                                }
                                                while (true) {
                                                    long j2 = cursorQuery.getLong(0);
                                                    String string = cursorQuery.getString(1);
                                                    ual.p(string);
                                                    arrayList3.add(Long.valueOf(j2));
                                                    f4lVar = f4lVar2;
                                                    try {
                                                        int iA0 = a0().A0(string, cursorQuery.getBlob(2));
                                                        if (iA0 > 0) {
                                                            Long l2 = (Long) map2.get(string);
                                                            map2.put(string, Long.valueOf((l2 == null ? 0L : l2.longValue()) + ((long) iA0)));
                                                        }
                                                        if (!cursorQuery.moveToNext()) {
                                                            break;
                                                        }
                                                        f4lVar2 = f4lVar;
                                                    } catch (SQLiteException e) {
                                                        e = e;
                                                        map2.clear();
                                                        f4l.m(k2lVar3);
                                                        k2lVar3.x.b("Error querying or deleting stale upload queue batches for diagnostics", e);
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        sQLiteDatabase.endTransaction();
                                                        i = 0;
                                                    }
                                                }
                                                cursorQuery.close();
                                                try {
                                                    if (arrayList3.isEmpty()) {
                                                        cursor = null;
                                                        break;
                                                    }
                                                    String strJoin = TextUtils.join(",", arrayList3);
                                                    StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 11);
                                                    sb.append("rowid in (");
                                                    sb.append(strJoin);
                                                    sb.append(')');
                                                    cursor = null;
                                                    try {
                                                        iDelete3 = i + sQLiteDatabase.delete("upload_queue", sb.toString(), null);
                                                        f4lVar2 = f4lVar;
                                                        sQLiteDatabaseS1 = sQLiteDatabase;
                                                        zrkVar3 = zrkVar;
                                                    } catch (SQLiteException e2) {
                                                        e = e2;
                                                        cursorQuery = cursor;
                                                        map2.clear();
                                                        f4l.m(k2lVar3);
                                                        k2lVar3.x.b("Error querying or deleting stale upload queue batches for diagnostics", e);
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        sQLiteDatabase.endTransaction();
                                                        i = 0;
                                                        if (i > 0) {
                                                            f4l.m(k2lVar3);
                                                            k2lVar3.F.b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(i));
                                                        }
                                                        for (Map.Entry entry : map2.entrySet()) {
                                                            K0(((Long) entry.getValue()).longValue(), 0L, (String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired");
                                                            str11 = str11;
                                                            str12 = str12;
                                                            str10 = str10;
                                                            k2lVar3 = k2lVar3;
                                                            str8 = str8;
                                                            str9 = str9;
                                                            zrkVar = zrkVar;
                                                        }
                                                        zrkVar2 = zrkVar;
                                                        str6 = str11;
                                                        k2lVar2 = k2lVar3;
                                                        str4 = str9;
                                                        str5 = str10;
                                                        str3 = str8;
                                                        str7 = str12;
                                                        ual.m(str);
                                                        P();
                                                        b0();
                                                        iH0 = zrkVar2.h0(str, z0l.B);
                                                        if (iH0 > 0) {
                                                            sQLiteDatabaseS0 = S0();
                                                            sQLiteDatabaseS0.beginTransaction();
                                                            try {
                                                                cursorRawQuery = sQLiteDatabaseS0.rawQuery("SELECT rowid, measurement_batch FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?", new String[]{str, String.valueOf(iH0)});
                                                                try {
                                                                    try {
                                                                        arrayList2 = new ArrayList();
                                                                        jA0 = 0;
                                                                        while (cursorRawQuery.moveToNext()) {
                                                                            arrayList2.add(Long.valueOf(cursorRawQuery.getLong(0)));
                                                                            jA0 += (long) a0().A0(str, cursorRawQuery.getBlob(1));
                                                                        }
                                                                        cursorRawQuery.close();
                                                                        iH1 = zrkVar2.h0(str, z0l.E);
                                                                        i2 = 0;
                                                                        iDelete2 = 0;
                                                                        while (i2 < arrayList2.size()) {
                                                                            int i3 = i2 + iH1;
                                                                            String strJoin2 = TextUtils.join(str6, arrayList2.subList(i2, Math.min(i3, arrayList2.size())));
                                                                            StringBuilder sb2 = new StringBuilder(String.valueOf(strJoin2).length() + 11);
                                                                            sb2.append(str7);
                                                                            sb2.append(strJoin2);
                                                                            sb2.append(')');
                                                                            iDelete2 += sQLiteDatabaseS0.delete(str5, sb2.toString(), null);
                                                                            i2 = i3;
                                                                        }
                                                                        sQLiteDatabaseS0.setTransactionSuccessful();
                                                                        sQLiteDatabaseS0.endTransaction();
                                                                        j = jA0;
                                                                    } catch (SQLiteException e3) {
                                                                        e = e3;
                                                                        f4l.m(k2lVar2);
                                                                        k2lVar2.x.c(k2l.d0(str), e, "Error deleting over the limit queued batches. appId");
                                                                        if (cursorRawQuery != null) {
                                                                            cursorRawQuery.close();
                                                                        }
                                                                        sQLiteDatabaseS0.endTransaction();
                                                                        j = 0;
                                                                        iDelete2 = 0;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    if (cursorRawQuery != null) {
                                                                        cursorRawQuery.close();
                                                                    }
                                                                    sQLiteDatabaseS0.endTransaction();
                                                                    throw th;
                                                                }
                                                            } catch (SQLiteException e4) {
                                                                e = e4;
                                                                cursorRawQuery = null;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                cursorRawQuery = null;
                                                                if (cursorRawQuery != null) {
                                                                    cursorRawQuery.close();
                                                                }
                                                                sQLiteDatabaseS0.endTransaction();
                                                                throw th;
                                                            }
                                                            if (iDelete2 > 0) {
                                                                f4l.m(k2lVar2);
                                                                k2lVar2.E.d("Deleted over the limit queued batches. appId, deletedEntries, deletedEvents", k2l.d0(str), Integer.valueOf(iDelete2), Long.valueOf(j));
                                                            }
                                                            if (j > 0) {
                                                                K0(j, 0L, str, "event_dropped_count", "sgtm_queue_over_limit");
                                                            }
                                                        }
                                                        arrayList = new ArrayList();
                                                        for (Map.Entry entry2 : map.entrySet()) {
                                                            String str13 = (String) entry2.getKey();
                                                            String str14 = (String) entry2.getValue();
                                                            StringBuilder sb3 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str14).length());
                                                            sb3.append(str13);
                                                            sb3.append('=');
                                                            sb3.append(str14);
                                                            arrayList.add(sb3.toString());
                                                        }
                                                        byte[] bArrA = g7lVar.a();
                                                        contentValues = new ContentValues();
                                                        contentValues.put(str4, str);
                                                        contentValues.put(str3, bArrA);
                                                        contentValues.put("upload_uri", str2);
                                                        contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList));
                                                        contentValues.put("upload_type", Integer.valueOf(g2lVar.q));
                                                        f4l f4lVar3 = f4lVar;
                                                        xe8 xe8Var2 = f4lVar3.C;
                                                        k2lVar = f4lVar3.x;
                                                        xe8Var2.getClass();
                                                        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                                        contentValues.put("retry_count", (Integer) 0);
                                                        if (l != null) {
                                                            contentValues.put("associated_row_id", l);
                                                        }
                                                        jInsert = S0().insert(str5, null, contentValues);
                                                        if (jInsert == -1) {
                                                            return jInsert;
                                                        }
                                                        f4l.m(k2lVar);
                                                        k2lVar.x.b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
                                                        return -1L;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        cursor2 = cursor;
                                                        if (cursor2 != null) {
                                                            cursor2.close();
                                                        }
                                                        sQLiteDatabase.endTransaction();
                                                        throw th;
                                                    }
                                                } catch (SQLiteException e5) {
                                                    e = e5;
                                                    cursor = null;
                                                    cursorQuery = cursor;
                                                    map2.clear();
                                                    f4l.m(k2lVar3);
                                                    k2lVar3.x.b("Error querying or deleting stale upload queue batches for diagnostics", e);
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    sQLiteDatabase.endTransaction();
                                                    i = 0;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    cursor = null;
                                                    cursor2 = cursor;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    sQLiteDatabase.endTransaction();
                                                    throw th;
                                                }
                                            } catch (SQLiteException e6) {
                                                e = e6;
                                                f4lVar = f4lVar2;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            cursor2 = cursorQuery;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                    } catch (SQLiteException e7) {
                                        e = e7;
                                        cursor = null;
                                        zrkVar = zrkVar3;
                                        sQLiteDatabase = sQLiteDatabaseS1;
                                        f4lVar = f4lVar2;
                                        cursorQuery = cursor;
                                        map2.clear();
                                        f4l.m(k2lVar3);
                                        k2lVar3.x.b("Error querying or deleting stale upload queue batches for diagnostics", e);
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        sQLiteDatabase.endTransaction();
                                        i = 0;
                                        if (i > 0) {
                                            f4l.m(k2lVar3);
                                            k2lVar3.F.b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(i));
                                        }
                                        while (r0.hasNext()) {
                                            K0(((Long) entry.getValue()).longValue(), 0L, (String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired");
                                            str11 = str11;
                                            str12 = str12;
                                            str10 = str10;
                                            k2lVar3 = k2lVar3;
                                            str8 = str8;
                                            str9 = str9;
                                            zrkVar = zrkVar;
                                        }
                                        zrkVar2 = zrkVar;
                                        str6 = str11;
                                        k2lVar2 = k2lVar3;
                                        str4 = str9;
                                        str5 = str10;
                                        str3 = str8;
                                        str7 = str12;
                                        ual.m(str);
                                        P();
                                        b0();
                                        iH0 = zrkVar2.h0(str, z0l.B);
                                        if (iH0 > 0) {
                                            sQLiteDatabaseS0 = S0();
                                            sQLiteDatabaseS0.beginTransaction();
                                            cursorRawQuery = sQLiteDatabaseS0.rawQuery("SELECT rowid, measurement_batch FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?", new String[]{str, String.valueOf(iH0)});
                                            arrayList2 = new ArrayList();
                                            jA0 = 0;
                                            while (cursorRawQuery.moveToNext()) {
                                                arrayList2.add(Long.valueOf(cursorRawQuery.getLong(0)));
                                                jA0 += (long) a0().A0(str, cursorRawQuery.getBlob(1));
                                            }
                                            cursorRawQuery.close();
                                            iH1 = zrkVar2.h0(str, z0l.E);
                                            i2 = 0;
                                            iDelete2 = 0;
                                            while (i2 < arrayList2.size()) {
                                                int i4 = i2 + iH1;
                                                String strJoin3 = TextUtils.join(str6, arrayList2.subList(i2, Math.min(i4, arrayList2.size())));
                                                StringBuilder sb4 = new StringBuilder(String.valueOf(strJoin3).length() + 11);
                                                sb4.append(str7);
                                                sb4.append(strJoin3);
                                                sb4.append(')');
                                                iDelete2 += sQLiteDatabaseS0.delete(str5, sb4.toString(), null);
                                                i2 = i4;
                                            }
                                            sQLiteDatabaseS0.setTransactionSuccessful();
                                            sQLiteDatabaseS0.endTransaction();
                                            j = jA0;
                                            if (iDelete2 > 0) {
                                                f4l.m(k2lVar2);
                                                k2lVar2.E.d("Deleted over the limit queued batches. appId, deletedEntries, deletedEvents", k2l.d0(str), Integer.valueOf(iDelete2), Long.valueOf(j));
                                            }
                                            if (j > 0) {
                                                K0(j, 0L, str, "event_dropped_count", "sgtm_queue_over_limit");
                                            }
                                        }
                                        arrayList = new ArrayList();
                                        while (r1.hasNext()) {
                                            String str15 = (String) entry2.getKey();
                                            String str16 = (String) entry2.getValue();
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str16).length());
                                            sb5.append(str15);
                                            sb5.append('=');
                                            sb5.append(str16);
                                            arrayList.add(sb5.toString());
                                        }
                                        byte[] bArrA2 = g7lVar.a();
                                        contentValues = new ContentValues();
                                        contentValues.put(str4, str);
                                        contentValues.put(str3, bArrA2);
                                        contentValues.put("upload_uri", str2);
                                        contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList));
                                        contentValues.put("upload_type", Integer.valueOf(g2lVar.q));
                                        f4l f4lVar4 = f4lVar;
                                        xe8 xe8Var3 = f4lVar4.C;
                                        k2lVar = f4lVar4.x;
                                        xe8Var3.getClass();
                                        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                        contentValues.put("retry_count", (Integer) 0);
                                        if (l != null) {
                                            contentValues.put("associated_row_id", l);
                                        }
                                        jInsert = S0().insert(str5, null, contentValues);
                                        if (jInsert == -1) {
                                            return jInsert;
                                        }
                                        f4l.m(k2lVar);
                                        k2lVar.x.b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
                                        return -1L;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursor = null;
                                        sQLiteDatabase = sQLiteDatabaseS1;
                                        cursor2 = cursor;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        sQLiteDatabase.endTransaction();
                                        throw th;
                                    }
                                } catch (SQLiteException e8) {
                                    e = e8;
                                    zrkVar = zrkVar3;
                                    sQLiteDatabase = sQLiteDatabaseS1;
                                    cursor = null;
                                    f4lVar = f4lVar2;
                                    cursorQuery = cursor;
                                    map2.clear();
                                    f4l.m(k2lVar3);
                                    k2lVar3.x.b("Error querying or deleting stale upload queue batches for diagnostics", e);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    sQLiteDatabase.endTransaction();
                                    i = 0;
                                    if (i > 0) {
                                        f4l.m(k2lVar3);
                                        k2lVar3.F.b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(i));
                                    }
                                    while (r0.hasNext()) {
                                        K0(((Long) entry.getValue()).longValue(), 0L, (String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired");
                                        str11 = str11;
                                        str12 = str12;
                                        str10 = str10;
                                        k2lVar3 = k2lVar3;
                                        str8 = str8;
                                        str9 = str9;
                                        zrkVar = zrkVar;
                                    }
                                    zrkVar2 = zrkVar;
                                    str6 = str11;
                                    k2lVar2 = k2lVar3;
                                    str4 = str9;
                                    str5 = str10;
                                    str3 = str8;
                                    str7 = str12;
                                    ual.m(str);
                                    P();
                                    b0();
                                    iH0 = zrkVar2.h0(str, z0l.B);
                                    if (iH0 > 0) {
                                        sQLiteDatabaseS0 = S0();
                                        sQLiteDatabaseS0.beginTransaction();
                                        cursorRawQuery = sQLiteDatabaseS0.rawQuery("SELECT rowid, measurement_batch FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?", new String[]{str, String.valueOf(iH0)});
                                        arrayList2 = new ArrayList();
                                        jA0 = 0;
                                        while (cursorRawQuery.moveToNext()) {
                                            arrayList2.add(Long.valueOf(cursorRawQuery.getLong(0)));
                                            jA0 += (long) a0().A0(str, cursorRawQuery.getBlob(1));
                                        }
                                        cursorRawQuery.close();
                                        iH1 = zrkVar2.h0(str, z0l.E);
                                        i2 = 0;
                                        iDelete2 = 0;
                                        while (i2 < arrayList2.size()) {
                                            int i5 = i2 + iH1;
                                            String strJoin4 = TextUtils.join(str6, arrayList2.subList(i2, Math.min(i5, arrayList2.size())));
                                            StringBuilder sb6 = new StringBuilder(String.valueOf(strJoin4).length() + 11);
                                            sb6.append(str7);
                                            sb6.append(strJoin4);
                                            sb6.append(')');
                                            iDelete2 += sQLiteDatabaseS0.delete(str5, sb6.toString(), null);
                                            i2 = i5;
                                        }
                                        sQLiteDatabaseS0.setTransactionSuccessful();
                                        sQLiteDatabaseS0.endTransaction();
                                        j = jA0;
                                        if (iDelete2 > 0) {
                                            f4l.m(k2lVar2);
                                            k2lVar2.E.d("Deleted over the limit queued batches. appId, deletedEntries, deletedEvents", k2l.d0(str), Integer.valueOf(iDelete2), Long.valueOf(j));
                                        }
                                        if (j > 0) {
                                            K0(j, 0L, str, "event_dropped_count", "sgtm_queue_over_limit");
                                        }
                                    }
                                    arrayList = new ArrayList();
                                    while (r1.hasNext()) {
                                        String str17 = (String) entry2.getKey();
                                        String str18 = (String) entry2.getValue();
                                        StringBuilder sb7 = new StringBuilder(String.valueOf(str17).length() + 1 + String.valueOf(str18).length());
                                        sb7.append(str17);
                                        sb7.append('=');
                                        sb7.append(str18);
                                        arrayList.add(sb7.toString());
                                    }
                                    byte[] bArrA3 = g7lVar.a();
                                    contentValues = new ContentValues();
                                    contentValues.put(str4, str);
                                    contentValues.put(str3, bArrA3);
                                    contentValues.put("upload_uri", str2);
                                    contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList));
                                    contentValues.put("upload_type", Integer.valueOf(g2lVar.q));
                                    f4l f4lVar5 = f4lVar;
                                    xe8 xe8Var4 = f4lVar5.C;
                                    k2lVar = f4lVar5.x;
                                    xe8Var4.getClass();
                                    contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                    contentValues.put("retry_count", (Integer) 0);
                                    if (l != null) {
                                        contentValues.put("associated_row_id", l);
                                    }
                                    jInsert = S0().insert(str5, null, contentValues);
                                    if (jInsert == -1) {
                                        return jInsert;
                                    }
                                    f4l.m(k2lVar);
                                    k2lVar.x.b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
                                    return -1L;
                                } catch (Throwable th7) {
                                    th = th7;
                                    sQLiteDatabase = sQLiteDatabaseS1;
                                }
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            sQLiteDatabase.endTransaction();
                        } catch (SQLiteException e9) {
                            e = e9;
                            cursor = null;
                        } catch (Throwable th8) {
                            th = th8;
                            cursor = null;
                        }
                        if (i > 0) {
                            f4l.m(k2lVar3);
                            k2lVar3.F.b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(i));
                        }
                        while (r0.hasNext()) {
                            K0(((Long) entry.getValue()).longValue(), 0L, (String) entry.getKey(), "event_dropped_count", "sgtm_queue_expired");
                            str11 = str11;
                            str12 = str12;
                            str10 = str10;
                            k2lVar3 = k2lVar3;
                            str8 = str8;
                            str9 = str9;
                            zrkVar = zrkVar;
                        }
                        zrkVar2 = zrkVar;
                        str6 = str11;
                        k2lVar2 = k2lVar3;
                        str4 = str9;
                        str5 = str10;
                        str3 = str8;
                    } else {
                        f4lVar = f4lVar2;
                        zrkVar2 = zrkVar3;
                        str6 = ",";
                        k2lVar2 = k2lVar3;
                        str3 = "measurement_batch";
                        str4 = "app_id";
                        str5 = "upload_queue";
                    }
                    str7 = str12;
                    ual.m(str);
                    P();
                    b0();
                    iH0 = zrkVar2.h0(str, z0l.B);
                    if (iH0 > 0) {
                        sQLiteDatabaseS0 = S0();
                        sQLiteDatabaseS0.beginTransaction();
                        cursorRawQuery = sQLiteDatabaseS0.rawQuery("SELECT rowid, measurement_batch FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?", new String[]{str, String.valueOf(iH0)});
                        arrayList2 = new ArrayList();
                        jA0 = 0;
                        while (cursorRawQuery.moveToNext()) {
                            arrayList2.add(Long.valueOf(cursorRawQuery.getLong(0)));
                            jA0 += (long) a0().A0(str, cursorRawQuery.getBlob(1));
                        }
                        cursorRawQuery.close();
                        iH1 = zrkVar2.h0(str, z0l.E);
                        i2 = 0;
                        iDelete2 = 0;
                        while (i2 < arrayList2.size()) {
                            int i6 = i2 + iH1;
                            String strJoin5 = TextUtils.join(str6, arrayList2.subList(i2, Math.min(i6, arrayList2.size())));
                            StringBuilder sb8 = new StringBuilder(String.valueOf(strJoin5).length() + 11);
                            sb8.append(str7);
                            sb8.append(strJoin5);
                            sb8.append(')');
                            iDelete2 += sQLiteDatabaseS0.delete(str5, sb8.toString(), null);
                            i2 = i6;
                        }
                        sQLiteDatabaseS0.setTransactionSuccessful();
                        sQLiteDatabaseS0.endTransaction();
                        j = jA0;
                        if (iDelete2 > 0) {
                            f4l.m(k2lVar2);
                            k2lVar2.E.d("Deleted over the limit queued batches. appId, deletedEntries, deletedEvents", k2l.d0(str), Integer.valueOf(iDelete2), Long.valueOf(j));
                        }
                        if (j > 0) {
                            K0(j, 0L, str, "event_dropped_count", "sgtm_queue_over_limit");
                        }
                    }
                } else {
                    f4lVar = f4lVar2;
                    str3 = "measurement_batch";
                    str4 = "app_id";
                    str5 = "upload_queue";
                    P();
                    b0();
                    if (O0() && (iDelete = S0().delete(str5, C0(), new String[0])) > 0) {
                        f4l.m(k2lVar3);
                        k2lVar3.F.b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(iDelete));
                    }
                    ual.m(str);
                    P();
                    b0();
                    try {
                        int iH2 = zrkVar3.h0(str, z0l.B);
                        if (iH2 > 0) {
                            S0().delete(str5, "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iH2)});
                        }
                    } catch (SQLiteException e10) {
                        f4l.m(k2lVar3);
                        k2lVar3.x.c(k2l.d0(str), e10, "Error deleting over the limit queued batches. appId");
                    }
                }
            } else {
                f4lVar = f4lVar2;
                str3 = "measurement_batch";
                str4 = "app_id";
                str5 = "upload_queue";
            }
        } else {
            f4lVar = f4lVar2;
            str3 = "measurement_batch";
            str4 = "app_id";
            str5 = "upload_queue";
        }
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            String str19 = (String) entry2.getKey();
            String str110 = (String) entry2.getValue();
            StringBuilder sb9 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str110).length());
            sb9.append(str19);
            sb9.append('=');
            sb9.append(str110);
            arrayList.add(sb9.toString());
        }
        byte[] bArrA4 = g7lVar.a();
        contentValues = new ContentValues();
        contentValues.put(str4, str);
        contentValues.put(str3, bArrA4);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", TextUtils.join("\r\n", arrayList));
        contentValues.put("upload_type", Integer.valueOf(g2lVar.q));
        f4l f4lVar6 = f4lVar;
        xe8 xe8Var5 = f4lVar6.C;
        k2lVar = f4lVar6.x;
        xe8Var5.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l != null) {
            contentValues.put("associated_row_id", l);
        }
        try {
            jInsert = S0().insert(str5, null, contentValues);
            if (jInsert == -1) {
                return jInsert;
            }
            f4l.m(k2lVar);
            k2lVar.x.b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            return -1L;
        } catch (SQLiteException e11) {
            f4l.m(k2lVar);
            k2lVar.x.c(str, e11, "Error storing MeasurementBatch to upload_queue. appId");
            return -1L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    public final List j0(String str, yal yalVar, int i) {
        ?? arrayList;
        P();
        b0();
        Cursor cursorQuery = null;
        try {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            if (TextUtils.isEmpty(str)) {
                sb.append("1=1");
            } else {
                sb.append("app_id=?");
                arrayList2.add(str);
            }
            sb.append(D0(yalVar.q));
            sb.append(" AND NOT ");
            sb.append(C0());
            cursorQuery = S0().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, sb.toString(), (String[]) arrayList2.toArray(new String[0]), null, null, "creation_timestamp ASC", i > 0 ? String.valueOf(i) : null);
            arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(0);
                String string = cursorQuery.getString(1);
                ual.p(string);
                wbl wblVarB0 = B0(j, string, cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                if (wblVarB0 != null) {
                    arrayList.add(wblVarB0);
                }
            }
        } catch (SQLiteException e) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.x.c(str, e, "Error when querying MeasurementBatch from upload_queue. appId");
            arrayList = Collections.EMPTY_LIST;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        return arrayList;
    }

    public final boolean k0(String str) {
        g2l[] g2lVarArr = {g2l.u};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(g2lVarArr[0].q));
        String strD0 = D0(arrayList);
        String strC0 = C0();
        return u0(cg5.r(new StringBuilder((strD0.length() + 61) + strC0.length()), "SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?", strD0, " AND NOT ", strC0), new String[]{str}) != 0;
    }

    public final void l0(Long l) {
        f4l f4lVar = (f4l) this.q;
        P();
        b0();
        try {
            if (S0().delete("upload_queue", "rowid=?", new String[]{l.toString()}) != 1) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.a("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.b("Failed to delete a MeasurementBatch in a upload_queue table", e);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    public final String m0() throws Throwable {
        SQLiteException e;
        Cursor cursorRawQuery;
        Cursor cursor = null;
        try {
            cursorRawQuery = S0().rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        String string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                        return string;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    k2l k2lVar = ((f4l) this.q).x;
                    f4l.m(k2lVar);
                    k2lVar.x.b("Database error getting next bundle app id", e);
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorRawQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0138 A[LOOP:1: B:57:0x0132->B:59:0x0138, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public final void n0() {
        int i;
        Cursor cursorQuery;
        wzk wzkVar = this;
        f4l f4lVar = (f4l) wzkVar.q;
        wzkVar.P();
        wzkVar.b0();
        if (wzkVar.O0()) {
            sbl sblVar = wzkVar.t;
            long jA = sblVar.A.w.a();
            xe8 xe8Var = f4lVar.C;
            k2l k2lVar = f4lVar.x;
            zrk zrkVar = f4lVar.v;
            xe8Var.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            HashMap map = null;
            Cursor cursor = null;
            if (Math.abs(jElapsedRealtime - jA) > ((Long) z0l.W.a(null)).longValue()) {
                sblVar.A.w.b(jElapsedRealtime);
                wzkVar.P();
                wzkVar.b0();
                if (wzkVar.O0()) {
                    SQLiteDatabase sQLiteDatabaseS0 = wzkVar.S0();
                    f4lVar.C.getClass();
                    String[] strArr = {String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) z0l.b0.a(null)).longValue())};
                    int iDelete = 0;
                    if (zrkVar.j0(null, z0l.Q0) && zrkVar.j0(null, z0l.W0)) {
                        sQLiteDatabaseS0.beginTransaction();
                        try {
                            cursorQuery = sQLiteDatabaseS0.query("queue", new String[]{"app_id", "events_count"}, "ABS(bundle_end_timestamp - ?) > CAST(? AS INTEGER)", strArr, null, null, null);
                            try {
                                try {
                                    HashMap map2 = new HashMap();
                                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                                        do {
                                            String string = cursorQuery.getString(0);
                                            if (string != null) {
                                                long j = cursorQuery.getLong(1);
                                                if (j <= 0) {
                                                    j = 1;
                                                }
                                                Long l = (Long) map2.get(string);
                                                map2.put(string, Long.valueOf((l != null ? l.longValue() : 0L) + j));
                                            }
                                        } while (cursorQuery.moveToNext());
                                    }
                                    int iDelete2 = sQLiteDatabaseS0.delete("queue", "ABS(bundle_end_timestamp - ?) > CAST(? AS INTEGER)", strArr);
                                    sQLiteDatabaseS0.setTransactionSuccessful();
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    sQLiteDatabaseS0.endTransaction();
                                    map = map2;
                                    i = iDelete2;
                                } catch (SQLiteException e) {
                                    e = e;
                                    f4l.m(k2lVar);
                                    k2lVar.x.b("Error querying or deleting stale bundles for diagnostics", e);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    sQLiteDatabaseS0.endTransaction();
                                    i = iDelete;
                                    if (map != null) {
                                        for (Map.Entry entry : map.entrySet()) {
                                            wzkVar.K0(((Long) entry.getValue()).longValue(), 0L, (String) entry.getKey(), "event_dropped_count", "expired");
                                            wzkVar = this;
                                        }
                                    }
                                    if (i > 0) {
                                        f4l.m(k2lVar);
                                        k2lVar.F.b("Deleted stale rows. rowsDeleted", Integer.valueOf(i));
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                sQLiteDatabaseS0.endTransaction();
                                throw th;
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            cursorQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            sQLiteDatabaseS0.endTransaction();
                            throw th;
                        }
                        if (map != null && i > 0) {
                            while (r10.hasNext()) {
                                wzkVar.K0(((Long) entry.getValue()).longValue(), 0L, (String) entry.getKey(), "event_dropped_count", "expired");
                                wzkVar = this;
                            }
                        }
                        if (i > 0) {
                            f4l.m(k2lVar);
                            k2lVar.F.b("Deleted stale rows. rowsDeleted", Integer.valueOf(i));
                        }
                    }
                    try {
                        iDelete = sQLiteDatabaseS0.delete("queue", "ABS(bundle_end_timestamp - ?) > CAST(? AS INTEGER)", strArr);
                    } catch (SQLiteException e3) {
                        f4l.m(k2lVar);
                        k2lVar.x.b("Error deleting stale bundles", e3);
                    }
                    i = iDelete;
                    if (map != null) {
                        while (r10.hasNext()) {
                            wzkVar.K0(((Long) entry.getValue()).longValue(), 0L, (String) entry.getKey(), "event_dropped_count", "expired");
                            wzkVar = this;
                        }
                    }
                    if (i > 0) {
                        f4l.m(k2lVar);
                        k2lVar.F.b("Deleted stale rows. rowsDeleted", Integer.valueOf(i));
                    }
                }
            }
        }
    }

    public final void o0(ArrayList arrayList) {
        f4l f4lVar = (f4l) this.q;
        P();
        b0();
        ual.p(arrayList);
        if (arrayList.size() == 0) {
            ds.i("Given Integer is zero");
            return;
        }
        if (O0()) {
            String strJoin = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb.append('(');
            sb.append(strJoin);
            sb.append(')');
            String string = sb.toString();
            if (u0(bjb.t(new StringBuilder(string.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", string, " AND retry_count =  2147483647 LIMIT 1"), null) > 0) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseS0 = S0();
                StringBuilder sb2 = new StringBuilder(string.length() + 127);
                sb2.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb2.append(string);
                sb2.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseS0.execSQL(sb2.toString());
            } catch (SQLiteException e) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.x.b("Error incrementing retry count. error", e);
            }
        }
    }

    public final void p0(Long l) {
        f4l f4lVar = (f4l) this.q;
        P();
        b0();
        if (O0()) {
            StringBuilder sb = new StringBuilder(l.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            if (u0(sb.toString(), null) > 0) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseS0 = S0();
                f4lVar.C.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(String.valueOf(jCurrentTimeMillis).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(jCurrentTimeMillis);
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder(string.length() + 34 + l.toString().length() + 29);
                sb3.append("UPDATE upload_queue");
                sb3.append(string);
                sb3.append(" WHERE rowid = ");
                sb3.append(l);
                sb3.append(" AND retry_count < 2147483647");
                sQLiteDatabaseS0.execSQL(sb3.toString());
            } catch (SQLiteException e) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.x.b("Error incrementing retry count. error", e);
            }
        }
    }

    public final Object q0(Cursor cursor, int i) {
        f4l f4lVar = (f4l) this.q;
        int type = cursor.getType(i);
        if (type == 0) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i));
        }
        if (type == 3) {
            return cursor.getString(i);
        }
        if (type != 4) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        k2l k2lVar3 = f4lVar.x;
        f4l.m(k2lVar3);
        k2lVar3.x.a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0098 A[Catch: SQLiteException -> 0x00b3, all -> 0x00cb, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x00b3, blocks: (B:11:0x0077, B:13:0x0098, B:16:0x00ac), top: B:28:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x00ac A[Catch: SQLiteException -> 0x00b3, all -> 0x00cb, TRY_ENTER, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x00b3, blocks: (B:11:0x0077, B:13:0x0098, B:16:0x00ac), top: B:28:0x0077 }] */
    public final long r0(String str) {
        ContentValues contentValues;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        P();
        b0();
        ual.m(str);
        ual.m("first_open_count");
        P();
        b0();
        SQLiteDatabase sQLiteDatabaseS0 = S0();
        sQLiteDatabaseS0.beginTransaction();
        long j = 0;
        try {
            try {
                StringBuilder sb = new StringBuilder(48);
                sb.append("select first_open_count from app2 where app_id=?");
                long jV0 = v0(sb.toString(), new String[]{str}, -1L);
                if (jV0 == -1) {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", (Integer) 0);
                    contentValues2.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseS0.insertWithOnConflict("app2", null, contentValues2, 5) == -1) {
                        k2l k2lVar = f4lVar.x;
                        f4l.m(k2lVar);
                        k2lVar.x.c(k2l.d0(str), "first_open_count", "Failed to insert column (got -1). appId");
                    } else {
                        jV0 = 0;
                        try {
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str);
                            contentValues.put("first_open_count", Long.valueOf(1 + jV0));
                            if (sQLiteDatabaseS0.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                                sQLiteDatabaseS0.setTransactionSuccessful();
                                return jV0;
                            }
                            k2l k2lVar2 = f4lVar.x;
                            f4l.m(k2lVar2);
                            k2lVar2.x.c(k2l.d0(str), "first_open_count", "Failed to update column (got 0). appId");
                        } catch (SQLiteException e) {
                            e = e;
                            j = jV0;
                            k2l k2lVar3 = f4lVar.x;
                            f4l.m(k2lVar3);
                            k2lVar3.x.d("Error inserting column. appId", k2l.d0(str), "first_open_count", e);
                            return j;
                        }
                    }
                } else {
                    contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", Long.valueOf(1 + jV0));
                    if (sQLiteDatabaseS0.update("app2", contentValues, "app_id = ?", new String[]{str}) == 0) {
                        sQLiteDatabaseS0.setTransactionSuccessful();
                        return jV0;
                    }
                    k2l k2lVar4 = f4lVar.x;
                    f4l.m(k2lVar4);
                    k2lVar4.x.c(k2l.d0(str), "first_open_count", "Failed to update column (got 0). appId");
                }
                return -1L;
            } catch (SQLiteException e2) {
                e = e2;
            }
        } finally {
            sQLiteDatabaseS0.endTransaction();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00de A[Catch: SQLiteException -> 0x01f8, all -> 0x0216, TryCatch #0 {SQLiteException -> 0x01f8, blocks: (B:16:0x006a, B:32:0x00ba, B:34:0x00de, B:35:0x00f0, B:36:0x00f4, B:37:0x0104, B:39:0x010a, B:40:0x011a, B:51:0x0146, B:53:0x014c, B:54:0x0156, B:56:0x0178, B:57:0x0186, B:58:0x0190, B:63:0x01ce, B:62:0x01be, B:66:0x01d5, B:45:0x0135, B:68:0x01e7), top: B:85:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00f0 A[Catch: SQLiteException -> 0x01f8, all -> 0x0216, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x01f8, blocks: (B:16:0x006a, B:32:0x00ba, B:34:0x00de, B:35:0x00f0, B:36:0x00f4, B:37:0x0104, B:39:0x010a, B:40:0x011a, B:51:0x0146, B:53:0x014c, B:54:0x0156, B:56:0x0178, B:57:0x0186, B:58:0x0190, B:63:0x01ce, B:62:0x01be, B:66:0x01d5, B:45:0x0135, B:68:0x01e7), top: B:85:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x010a A[Catch: SQLiteException -> 0x01f8, all -> 0x0216, TryCatch #0 {SQLiteException -> 0x01f8, blocks: (B:16:0x006a, B:32:0x00ba, B:34:0x00de, B:35:0x00f0, B:36:0x00f4, B:37:0x0104, B:39:0x010a, B:40:0x011a, B:51:0x0146, B:53:0x014c, B:54:0x0156, B:56:0x0178, B:57:0x0186, B:58:0x0190, B:63:0x01ce, B:62:0x01be, B:66:0x01d5, B:45:0x0135, B:68:0x01e7), top: B:85:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:42:0x012f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0133  */
    /* JADX WARN: Code duplicated, block: B:45:0x0135 A[Catch: SQLiteException -> 0x01f8, all -> 0x0216, TryCatch #0 {SQLiteException -> 0x01f8, blocks: (B:16:0x006a, B:32:0x00ba, B:34:0x00de, B:35:0x00f0, B:36:0x00f4, B:37:0x0104, B:39:0x010a, B:40:0x011a, B:51:0x0146, B:53:0x014c, B:54:0x0156, B:56:0x0178, B:57:0x0186, B:58:0x0190, B:63:0x01ce, B:62:0x01be, B:66:0x01d5, B:45:0x0135, B:68:0x01e7), top: B:85:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x013c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:51:0x0146 A[Catch: SQLiteException -> 0x01f8, all -> 0x0216, TryCatch #0 {SQLiteException -> 0x01f8, blocks: (B:16:0x006a, B:32:0x00ba, B:34:0x00de, B:35:0x00f0, B:36:0x00f4, B:37:0x0104, B:39:0x010a, B:40:0x011a, B:51:0x0146, B:53:0x014c, B:54:0x0156, B:56:0x0178, B:57:0x0186, B:58:0x0190, B:63:0x01ce, B:62:0x01be, B:66:0x01d5, B:45:0x0135, B:68:0x01e7), top: B:85:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x014b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0178 A[Catch: SQLiteException -> 0x01f8, all -> 0x0216, LOOP:0: B:56:0x0178->B:97:?, LOOP_START, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x01f8, blocks: (B:16:0x006a, B:32:0x00ba, B:34:0x00de, B:35:0x00f0, B:36:0x00f4, B:37:0x0104, B:39:0x010a, B:40:0x011a, B:51:0x0146, B:53:0x014c, B:54:0x0156, B:56:0x0178, B:57:0x0186, B:58:0x0190, B:63:0x01ce, B:62:0x01be, B:66:0x01d5, B:45:0x0135, B:68:0x01e7), top: B:85:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ce A[Catch: SQLiteException -> 0x01f8, all -> 0x0216, TryCatch #0 {SQLiteException -> 0x01f8, blocks: (B:16:0x006a, B:32:0x00ba, B:34:0x00de, B:35:0x00f0, B:36:0x00f4, B:37:0x0104, B:39:0x010a, B:40:0x011a, B:51:0x0146, B:53:0x014c, B:54:0x0156, B:56:0x0178, B:57:0x0186, B:58:0x0190, B:63:0x01ce, B:62:0x01be, B:66:0x01d5, B:45:0x0135, B:68:0x01e7), top: B:85:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01d5 A[Catch: SQLiteException -> 0x01f8, all -> 0x0216, TryCatch #0 {SQLiteException -> 0x01f8, blocks: (B:16:0x006a, B:32:0x00ba, B:34:0x00de, B:35:0x00f0, B:36:0x00f4, B:37:0x0104, B:39:0x010a, B:40:0x011a, B:51:0x0146, B:53:0x014c, B:54:0x0156, B:56:0x0178, B:57:0x0186, B:58:0x0190, B:63:0x01ce, B:62:0x01be, B:66:0x01d5, B:45:0x0135, B:68:0x01e7), top: B:85:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void s0(String str, long j, long j2, e9a e9aVar) {
        ?? IsEmpty;
        ?? string;
        String[] strArr;
        String str2;
        String string2;
        ?? r3;
        long jV0;
        long j3;
        String[] strArr2;
        String str3;
        long j4;
        k6l k6lVar;
        f4l f4lVar = (f4l) this.q;
        P();
        b0();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseS0 = S0();
                IsEmpty = TextUtils.isEmpty(str);
                if (IsEmpty != 0) {
                    String[] strArr3 = j2 != -1 ? new String[]{String.valueOf(j2), String.valueOf(j)} : new String[]{String.valueOf(j)};
                    str2 = j2 != -1 ? "rowid <= ? and " : "";
                    StringBuilder sb = new StringBuilder(str2.length() + 148);
                    sb.append("select app_id, metadata_fingerprint from raw_events where ");
                    sb.append(str2);
                    sb.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                    cursorRawQuery = sQLiteDatabaseS0.rawQuery(sb.toString(), strArr3);
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            string = cursorRawQuery.getString(0);
                            try {
                                string2 = cursorRawQuery.getString(1);
                                cursorRawQuery.close();
                                r3 = string;
                                cursorRawQuery = sQLiteDatabaseS0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r3, string2}, null, null, "rowid", "2");
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        k7l k7lVar = (k7l) ((i7l) ybl.L0(k7l.Z(), cursorRawQuery.getBlob(0))).e();
                                        if (cursorRawQuery.moveToNext()) {
                                            k2l k2lVar = f4lVar.x;
                                            f4l.m(k2lVar);
                                            k2lVar.A.b("Get multiple raw event metadata records, expected one. appId", k2l.d0(r3));
                                        }
                                        cursorRawQuery.close();
                                        e9aVar.b = k7lVar;
                                        jV0 = v0("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r3, string2}, -1L);
                                        if (j2 == -1) {
                                            if (jV0 != -1) {
                                                j3 = -1;
                                            } else {
                                                str3 = "app_id = ? and metadata_fingerprint = ?";
                                                strArr2 = new String[]{r3, string2};
                                            }
                                            cursorRawQuery = sQLiteDatabaseS0.query("raw_events", new String[]{"rowid", "name", "timestamp", "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                            if (cursorRawQuery.moveToFirst()) {
                                                do {
                                                    j4 = cursorRawQuery.getLong(0);
                                                    byte[] blob = cursorRawQuery.getBlob(3);
                                                    long j5 = cursorRawQuery.getLong(4);
                                                    try {
                                                        k6lVar = (k6l) ybl.L0(n6l.J(), blob);
                                                        k6lVar.o(cursorRawQuery.getString(1));
                                                        long j6 = cursorRawQuery.getLong(2);
                                                        k6lVar.c();
                                                        ((n6l) k6lVar.t).Q(j6);
                                                        k6lVar.c();
                                                        ((n6l) k6lVar.t).t(j5);
                                                        if (!e9aVar.c(j4, (n6l) k6lVar.e())) {
                                                            break;
                                                        }
                                                    } catch (IOException e) {
                                                        k2l k2lVar2 = f4lVar.x;
                                                        f4l.m(k2lVar2);
                                                        k2lVar2.x.c(k2l.d0(r3), e, "Data loss. Failed to merge raw event. appId");
                                                    }
                                                } while (cursorRawQuery.moveToNext());
                                            } else {
                                                k2l k2lVar3 = f4lVar.x;
                                                f4l.m(k2lVar3);
                                                k2lVar3.A.b("Raw event data disappeared while in transaction. appId", k2l.d0(r3));
                                            }
                                        } else {
                                            j3 = j2;
                                        }
                                        if (j3 != -1) {
                                            if (jV0 != -1) {
                                                jV0 = Math.min(j3, jV0);
                                            } else {
                                                jV0 = j3;
                                            }
                                        }
                                        str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        strArr2 = new String[]{r3, string2, String.valueOf(jV0)};
                                        cursorRawQuery = sQLiteDatabaseS0.query("raw_events", new String[]{"rowid", "name", "timestamp", "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                        if (cursorRawQuery.moveToFirst()) {
                                            do {
                                                j4 = cursorRawQuery.getLong(0);
                                                byte[] blob2 = cursorRawQuery.getBlob(3);
                                                long j7 = cursorRawQuery.getLong(4);
                                                k6lVar = (k6l) ybl.L0(n6l.J(), blob2);
                                                k6lVar.o(cursorRawQuery.getString(1));
                                                long j8 = cursorRawQuery.getLong(2);
                                                k6lVar.c();
                                                ((n6l) k6lVar.t).Q(j8);
                                                k6lVar.c();
                                                ((n6l) k6lVar.t).t(j7);
                                                if (!e9aVar.c(j4, (n6l) k6lVar.e())) {
                                                    break;
                                                    break;
                                                }
                                            } while (cursorRawQuery.moveToNext());
                                        } else {
                                            k2l k2lVar4 = f4lVar.x;
                                            f4l.m(k2lVar4);
                                            k2lVar4.A.b("Raw event data disappeared while in transaction. appId", k2l.d0(r3));
                                        }
                                    } catch (IOException e2) {
                                        k2l k2lVar5 = f4lVar.x;
                                        f4l.m(k2lVar5);
                                        k2lVar5.x.c(k2l.d0(r3), e2, "Data loss. Failed to merge raw event metadata. appId");
                                    }
                                } else {
                                    k2l k2lVar6 = f4lVar.x;
                                    f4l.m(k2lVar6);
                                    k2lVar6.x.b("Raw event metadata record is missing. appId", k2l.d0(r3));
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                k2l k2lVar7 = f4lVar.x;
                                f4l.m(k2lVar7);
                                k2lVar7.x.c(k2l.d0(string), e, "Data loss. Error selecting raw event. appId");
                            }
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        string = str;
                    }
                } else {
                    try {
                        if (j2 != -1) {
                            String str4 = str;
                            strArr = new String[]{str4, String.valueOf(j2)};
                            IsEmpty = str4;
                        } else {
                            String str5 = str;
                            strArr = new String[]{str5};
                            IsEmpty = str5;
                        }
                        str2 = j2 != -1 ? " and rowid <= ?" : "";
                        StringBuilder sb2 = new StringBuilder(str2.length() + 84);
                        sb2.append("select metadata_fingerprint from raw_events where app_id = ?");
                        sb2.append(str2);
                        sb2.append(" order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseS0.rawQuery(sb2.toString(), strArr);
                        if (cursorRawQuery.moveToFirst()) {
                            string2 = cursorRawQuery.getString(0);
                            cursorRawQuery.close();
                            r3 = IsEmpty;
                            cursorRawQuery = sQLiteDatabaseS0.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{r3, string2}, null, null, "rowid", "2");
                            if (cursorRawQuery.moveToFirst()) {
                                k2l k2lVar8 = f4lVar.x;
                                f4l.m(k2lVar8);
                                k2lVar8.x.b("Raw event metadata record is missing. appId", k2l.d0(r3));
                            } else {
                                k7l k7lVar2 = (k7l) ((i7l) ybl.L0(k7l.Z(), cursorRawQuery.getBlob(0))).e();
                                if (cursorRawQuery.moveToNext()) {
                                    k2l k2lVar9 = f4lVar.x;
                                    f4l.m(k2lVar9);
                                    k2lVar9.A.b("Get multiple raw event metadata records, expected one. appId", k2l.d0(r3));
                                }
                                cursorRawQuery.close();
                                e9aVar.b = k7lVar2;
                                jV0 = v0("select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;", new String[]{r3, string2}, -1L);
                                if (j2 == -1) {
                                    if (jV0 != -1) {
                                        j3 = -1;
                                    } else {
                                        str3 = "app_id = ? and metadata_fingerprint = ?";
                                        strArr2 = new String[]{r3, string2};
                                    }
                                    cursorRawQuery = sQLiteDatabaseS0.query("raw_events", new String[]{"rowid", "name", "timestamp", "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                    if (cursorRawQuery.moveToFirst()) {
                                        do {
                                            j4 = cursorRawQuery.getLong(0);
                                            byte[] blob3 = cursorRawQuery.getBlob(3);
                                            long j9 = cursorRawQuery.getLong(4);
                                            k6lVar = (k6l) ybl.L0(n6l.J(), blob3);
                                            k6lVar.o(cursorRawQuery.getString(1));
                                            long j10 = cursorRawQuery.getLong(2);
                                            k6lVar.c();
                                            ((n6l) k6lVar.t).Q(j10);
                                            k6lVar.c();
                                            ((n6l) k6lVar.t).t(j9);
                                            if (!e9aVar.c(j4, (n6l) k6lVar.e())) {
                                                break;
                                                break;
                                            }
                                        } while (cursorRawQuery.moveToNext());
                                    } else {
                                        k2l k2lVar10 = f4lVar.x;
                                        f4l.m(k2lVar10);
                                        k2lVar10.A.b("Raw event data disappeared while in transaction. appId", k2l.d0(r3));
                                    }
                                } else {
                                    j3 = j2;
                                }
                                if (j3 != -1) {
                                    if (jV0 != -1) {
                                        jV0 = Math.min(j3, jV0);
                                    } else {
                                        jV0 = j3;
                                    }
                                }
                                str3 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                strArr2 = new String[]{r3, string2, String.valueOf(jV0)};
                                cursorRawQuery = sQLiteDatabaseS0.query("raw_events", new String[]{"rowid", "name", "timestamp", "data", "elapsed_time"}, str3, strArr2, null, null, "rowid", null);
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        j4 = cursorRawQuery.getLong(0);
                                        byte[] blob4 = cursorRawQuery.getBlob(3);
                                        long j11 = cursorRawQuery.getLong(4);
                                        k6lVar = (k6l) ybl.L0(n6l.J(), blob4);
                                        k6lVar.o(cursorRawQuery.getString(1));
                                        long j12 = cursorRawQuery.getLong(2);
                                        k6lVar.c();
                                        ((n6l) k6lVar.t).Q(j12);
                                        k6lVar.c();
                                        ((n6l) k6lVar.t).t(j11);
                                        if (!e9aVar.c(j4, (n6l) k6lVar.e())) {
                                            break;
                                            break;
                                        }
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    k2l k2lVar11 = f4lVar.x;
                                    f4l.m(k2lVar11);
                                    k2lVar11.A.b("Raw event data disappeared while in transaction. appId", k2l.d0(r3));
                                }
                            }
                        }
                    } catch (SQLiteException e5) {
                        e = e5;
                        string = IsEmpty;
                        k2l k2lVar12 = f4lVar.x;
                        f4l.m(k2lVar12);
                        k2lVar12.x.c(k2l.d0(string), e, "Data loss. Error selecting raw event. appId");
                    }
                }
            } finally {
                if (0 != 0) {
                    cursorRawQuery.close();
                }
            }
        } catch (SQLiteException e6) {
            e = e6;
            IsEmpty = str;
        }
    }

    public final long u0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = S0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                k2l k2lVar = ((f4l) this.q).x;
                f4l.m(k2lVar);
                k2lVar.x.c(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long v0(String str, String[] strArr, long j) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = S0().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j;
            } catch (SQLiteException e) {
                k2l k2lVar = ((f4l) this.q).x;
                f4l.m(k2lVar);
                k2lVar.x.c(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final String w0(String str, String[] strArr) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = S0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e) {
                k2l k2lVar = ((f4l) this.q).x;
                f4l.m(k2lVar);
                k2lVar.x.c(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final void x0(ContentValues contentValues) {
        f4l f4lVar = (f4l) this.q;
        try {
            SQLiteDatabase sQLiteDatabaseS0 = S0();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.z.b("Value of the primary key is not set.", k2l.d0("app_id"));
                return;
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append("app_id = ?");
            if (sQLiteDatabaseS0.update("consent_settings", contentValues, sb.toString(), new String[]{asString}) == 0 && sQLiteDatabaseS0.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.x.c(k2l.d0("consent_settings"), k2l.d0("app_id"), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e) {
            k2l k2lVar3 = f4lVar.x;
            f4l.m(k2lVar3);
            k2lVar3.x.d("Error storing into table. key", k2l.d0("consent_settings"), k2l.d0("app_id"), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    public final tsk y0(String str, String str2, String str3) throws Throwable {
        Cursor cursorQuery;
        Boolean boolValueOf;
        f4l f4lVar = (f4l) this.q;
        ual.m(str2);
        ual.m(str3);
        P();
        b0();
        Cursor cursor = null;
        try {
            cursorQuery = S0().query(str, (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str2, str3}, null, null, null);
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long j = cursorQuery.getLong(0);
                        long j2 = cursorQuery.getLong(1);
                        long j3 = cursorQuery.getLong(2);
                        long j4 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                        Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                        Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                        Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                        if (cursorQuery.isNull(7)) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                        }
                        tsk tskVar = new tsk(str2, str3, j, j2, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j3, j4, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                        if (cursorQuery.moveToNext()) {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.x.b("Got multiple records for event aggregates, expected one. appId", k2l.d0(str2));
                        }
                        cursorQuery.close();
                        return tskVar;
                    }
                } catch (SQLiteException e) {
                    e = e;
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.d("Error querying events. appId", k2l.d0(str2), f4lVar.B.a(str3), e);
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final void z0(String str, tsk tskVar) {
        f4l f4lVar = (f4l) this.q;
        ual.p(tskVar);
        P();
        b0();
        ContentValues contentValues = new ContentValues();
        String str2 = tskVar.a;
        contentValues.put("app_id", str2);
        contentValues.put("name", tskVar.b);
        contentValues.put("lifetime_count", Long.valueOf(tskVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(tskVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(tskVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(tskVar.g));
        contentValues.put("last_bundled_day", tskVar.h);
        contentValues.put("last_sampled_complex_event_id", tskVar.i);
        contentValues.put("last_sampling_rate", tskVar.j);
        contentValues.put("current_session_count", Long.valueOf(tskVar.e));
        Boolean bool = tskVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (S0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.x.b("Failed to insert/update event aggregates (got -1). appId", k2l.d0(str2));
            }
        } catch (SQLiteException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.c(k2l.d0(str2), e, "Error storing event aggregates. appId");
        }
    }
}
