package defpackage;

import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e4 {
    public static final String[] g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};
    public static final SimpleDateFormat h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
    public final String a;
    public final String b;
    public final String c;
    public final Date d;
    public final long e;
    public final long f;

    public e4(String str, String str2, String str3, Date date, long j, long j2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = date;
        this.e = j;
        this.f = j2;
    }

    public static e4 a(ho hoVar) {
        String str = hoVar.d;
        if (str == null) {
            str = "";
        }
        return new e4(hoVar.b, String.valueOf(hoVar.c), str, new Date(hoVar.m), hoVar.e, hoVar.j);
    }

    public static e4 b(Map map) throws d4 {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            String str = g[i];
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new d4(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
        try {
            return new e4((String) map.get("experimentId"), (String) map.get("variantId"), map.containsKey("triggerEvent") ? (String) map.get("triggerEvent") : "", h.parse((String) map.get("experimentStartTime")), Long.parseLong((String) map.get("triggerTimeoutMillis")), Long.parseLong((String) map.get("timeToLiveMillis")));
        } catch (NumberFormatException e) {
            throw new d4("Could not process experiment: one of the durations could not be converted into a long.", e);
        } catch (ParseException e2) {
            throw new d4("Could not process experiment: parsing experiment start time failed.", e2);
        }
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final ho e() {
        ho hoVar = new ho();
        hoVar.a = "frc";
        hoVar.m = this.d.getTime();
        hoVar.b = this.a;
        hoVar.c = this.b;
        String str = this.c;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        hoVar.d = str;
        hoVar.e = this.e;
        hoVar.j = this.f;
        return hoVar;
    }
}
