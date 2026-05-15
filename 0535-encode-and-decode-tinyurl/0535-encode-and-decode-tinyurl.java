public class Codec {

    String alpha = "0123456789ABCDEFGHIJKLMNOPQRSTUWXYZabcdefghijklmnopqrstuvwxyz";
    int lenalpha = 0;
    
    int HASHLEN = 7;

    Map<String,String> urlmap;
    
    public Codec(){
        this.lenalpha = alpha.length();
        
        urlmap = new HashMap<>();
    }
    // Encodes a URL to a shortened URL.
    public String encode(String longUrl) {
        String hash = getHash();
        urlmap.put(hash, longUrl);
        return hash;
    }

    // Decodes a shortened URL to its original URL.
    public String decode(String shortUrl) {
        return urlmap.get(shortUrl);
    }
    
    private String getHash(){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < HASHLEN; i++){
            sb.append( alpha.charAt((int)(lenalpha * Math.random())) );
        }
        return sb.toString();
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(url));

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna