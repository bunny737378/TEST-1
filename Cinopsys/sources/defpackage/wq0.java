package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class wq0 {
    public final long a;

    public wq0(long j) {
        this.a = j;
    }

    public static wq0 a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    wq0 wq0Var = jsonReader.peek() == JsonToken.STRING ? new wq0(Long.parseLong(jsonReader.nextString())) : new wq0(jsonReader.nextLong());
                    jsonReader.close();
                    return wq0Var;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof wq0) && this.a == ((wq0) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return cg5.q(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
