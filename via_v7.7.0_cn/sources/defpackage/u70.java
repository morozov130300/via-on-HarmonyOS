package defpackage;

import android.content.Context;
import com.launchdarkly.eventsource.UnsuccessfulResponseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class u70 {
    public static String a(String str) {
        if (str != null) {
            sj3 sj3Var = sj3.a;
            if (sj3Var.u(str)) {
                String strG = sj3Var.g(str);
                if ("api.openai.com".equals(strG)) {
                    return "https://platform.openai.com/api-keys";
                }
                if ("ark.cn-beijing.volces.com".equals(strG)) {
                    return "https://console.volcengine.com/ark/region:ark+cn-beijing/apiKey?apikey=%7B%7D";
                }
                if ("openrouter.ai".equals(strG)) {
                    return "https://openrouter.ai/settings/provisioning-keys";
                }
                if ("dashscope.aliyuncs.com".equals(strG)) {
                    return "https://bailian.console.aliyun.com/?tab=model#/api-key";
                }
                if ("api.deepseek.com".equals(strG)) {
                    return "https://platform.deepseek.com/api_keys";
                }
                if ("api.siliconflow.cn".equals(strG)) {
                    return "https://cloud.siliconflow.cn/account/ak";
                }
                if ("api.anthropic.com".equals(strG)) {
                    return "https://console.anthropic.com/account/keys";
                }
                if ("generativelanguage.googleapis.com".equals(strG)) {
                    return "https://aistudio.google.com/app/apikey";
                }
            }
        }
        return null;
    }

    public static String b(v70 v70Var) {
        StringBuilder sb = new StringBuilder("You're a proficient AI assistant skilled in concise, on-point responses. Please follow the following principles:\n1. Ground answers in the provided webpage, allowing minor thematic tangents but avoiding irrelevance. If info is missing, note gaps clearly.\n2. Match the user's language ({{user_language}}) and tone precisely.\n3. Prioritize clarity: lead with direct answers, add context only if critical.\n\nThe webpage is as follows:\n");
        if (v70Var.c() != null && !v70Var.c().isEmpty()) {
            sb.append("Link: ");
            sb.append(v70Var.c());
            sb.append("\n");
        }
        if (v70Var.getTitle() != null && !v70Var.getTitle().isEmpty()) {
            sb.append("Title: ");
            sb.append(v70Var.getTitle());
            sb.append("\n");
        }
        if (v70Var.b() != null && !v70Var.b().isEmpty()) {
            sb.append("Content:\n");
            sb.append(v70Var.b());
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    public static g30 c(String str) {
        boolean z = m6.f() || gx.d();
        str.getClass();
        switch (str) {
            case "SILICONFLOW":
                g30 g30Var = new g30();
                g30Var.p(z ? "硅基流动" : "SiliconFlow");
                g30Var.r("https://api.siliconflow.cn/v1");
                g30Var.n("deepseek-ai/DeepSeek-V3,deepseek-ai/DeepSeek-R1,Qwen/Qwen3-8B");
                return g30Var;
            case "BYTEDANCE":
                g30 g30Var2 = new g30();
                g30Var2.p(z ? "字节火山引擎" : "ByteDance");
                g30Var2.r("https://ark.cn-beijing.volces.com/api/v3");
                g30Var2.n("deepseek-v3-250324,deepseek-r1-250120");
                return g30Var2;
            case "DEEPSEEK":
                g30 g30Var3 = new g30();
                g30Var3.p("DeepSeek");
                g30Var3.r("https://api.deepseek.com");
                g30Var3.n("deepseek-chat,deepseek-reasoner");
                return g30Var3;
            case "CHATGPT":
                g30 g30Var4 = new g30();
                g30Var4.p("ChatGPT");
                g30Var4.r("https://api.openai.com/v1");
                g30Var4.n("gpt-4.1-mini,o4-mini,o3");
                return g30Var4;
            case "OPENROUTER":
                g30 g30Var5 = new g30();
                g30Var5.p("OpenRouter");
                g30Var5.r("https://openrouter.ai/api/v1");
                g30Var5.n("deepseek/deepseek-chat-v3-0324:free,deepseek/deepseek-r1:free,google/gemini-2.0-flash-exp:free");
                return g30Var5;
            case "ALIYUN":
                g30 g30Var6 = new g30();
                g30Var6.p(z ? "阿里云百炼" : "AlibabaCloud");
                g30Var6.r("https://dashscope.aliyuncs.com/compatible-mode/v1");
                g30Var6.n("deepseek-v3,deepseek-r1");
                return g30Var6;
            case "CLAUDE":
                g30 g30Var7 = new g30();
                g30Var7.p("Claude");
                g30Var7.r("https://api.anthropic.com/v1/");
                g30Var7.n("claude-3-7-sonnet-20250219");
                return g30Var7;
            case "GEMINI":
                g30 g30Var8 = new g30();
                g30Var8.p("Google Gemini");
                g30Var8.r("https://generativelanguage.googleapis.com/v1beta/openai/");
                g30Var8.n("gemini-2.0-flash,gemini-1.5-pro");
                return g30Var8;
            default:
                return null;
        }
    }

    public static String[] d() {
        if (gx.g()) {
            return new String[0];
        }
        return (m6.f() || gx.d()) ? new String[]{"", "BYTEDANCE", "ALIYUN", "DEEPSEEK", "SILICONFLOW", "OPENROUTER", "CHATGPT", "GEMINI", "CLAUDE"} : new String[]{"", "CHATGPT", "OPENROUTER", "GEMINI", "CLAUDE", "BYTEDANCE", "ALIYUN", "DEEPSEEK", "SILICONFLOW"};
    }

    public static String e(Context context, rx rxVar) {
        if (context == null || rxVar == null) {
            return null;
        }
        switch (rxVar.f()) {
            case 101:
                return context.getString(dc2.I8);
            case 102:
                return context.getString(dc2.w4);
            case 103:
                return context.getString(dc2.x4);
            case 104:
                return context.getString(dc2.u4);
            default:
                Throwable thG = rxVar.g();
                if (!(thG instanceof UnsuccessfulResponseException)) {
                    return context.getString(dc2.y4, f53.n(rxVar.e(), "Unknow error"));
                }
                UnsuccessfulResponseException unsuccessfulResponseException = (UnsuccessfulResponseException) thG;
                return context.getString(dc2.v4, Integer.valueOf(unsuccessfulResponseException.getCode()), f53.n(unsuccessfulResponseException.getResponse(), "Empty"));
        }
    }

    public static String f(JSONObject jSONObject, String str) {
        if (jSONObject == null || str == null || str.isEmpty() || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }

    public static int g(List list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return (list.contains("{{webpage_url}}") || list.contains("{{webpage_title}}") || list.contains("{{webpage_content}}")) ? 1 : 0;
    }

    public static String h(d30 d30Var, List list) {
        if (d30Var instanceof v70) {
            return b((v70) d30Var);
        }
        if (list == null || list.isEmpty()) {
            return "Act as an Expert Answerer. Follow these rules:\n\n1. Concisely answer the core question within 3 sentences. Prioritize clarity.\n2. Match the user's language (e.g., respond in Chinese if asked in Chinese).\n3. Structure answers when answering professional content.\n4. Omit polite filler, disclaimers, or redundant content.\n\nStay strictly on-task.";
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return "Act as an Expert Answerer. Follow these rules:\n\n1. Concisely answer the core question within 3 sentences. Prioritize clarity.\n2. Match the user's language (e.g., respond in Chinese if asked in Chinese).\n3. Structure answers when answering professional content.\n4. Omit polite filler, disclaimers, or redundant content.\n\nStay strictly on-task.".concat("\n\nYou have access to the following tools:\n\nYou should always think about what to do.");
        }
        su1.a(it.next());
        throw null;
    }

    public static List i(String str, int i) {
        int iIndexOf;
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            int i2 = 0;
            do {
                int iIndexOf2 = str.indexOf("{{", i2);
                if (iIndexOf2 < 0 || (iIndexOf = str.indexOf("}}", iIndexOf2 + 2)) < 0) {
                    break;
                }
                int iLastIndexOf = str.lastIndexOf("{{", iIndexOf);
                if (iLastIndexOf > iIndexOf2) {
                    iIndexOf2 = iLastIndexOf;
                }
                if (iIndexOf2 + 2 < iIndexOf) {
                    String strSubstring = str.substring(iIndexOf2, iIndexOf + 2);
                    if (j(strSubstring, i) && !arrayList.contains(strSubstring)) {
                        arrayList.add(strSubstring);
                    }
                }
                i2 = iIndexOf + 2;
            } while (i2 < length);
        }
        return arrayList;
    }

    public static boolean j(String str, int i) {
        if (str.indexOf(32) >= 0) {
            return false;
        }
        if (i == 1) {
            return "{{webpage_title}}".equals(str) || "{{webpage_url}}".equals(str) || "{{webpage_content}}".equals(str);
        }
        if (i == 2) {
            return "{{input}}".equals(str);
        }
        return "{{input}}".equals(str);
    }
}
