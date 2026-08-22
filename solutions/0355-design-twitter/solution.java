class Tweet {
    int tweetId;
    int userId;
    int time;
    int index;

    Tweet(int tweetId, int userId, int time, int index) {
        this.tweetId = tweetId;
        this.userId = userId;
        this.time = time;
        this.index = index;
    }
}

class Twitter {

    Map<Integer, List<Tweet>> tweets = new HashMap<>();
    Map<Integer, Set<Integer>> following = new HashMap<>();

    int time = 0;

    public Twitter() {}

    public void postTweet(int userId, int tweetId) {

        tweets.putIfAbsent(userId, new ArrayList<>());

        List<Tweet> list = tweets.get(userId);

        int index = list.size();

        list.add(new Tweet(tweetId, userId, time++, index));
    }

    public List<Integer> getNewsFeed(int userId) {

        List<Tweet> allTweets = new ArrayList<>();

        // User's own tweets
        if (tweets.containsKey(userId)) {
            allTweets.addAll(tweets.get(userId));
        }

        // Tweets of people user follows
        if (following.containsKey(userId)) {

            for (int followeeId : following.get(userId)) {

                if (tweets.containsKey(followeeId)) {
                    allTweets.addAll(tweets.get(followeeId));
                }
            }
        }

        // Sort newest -> oldest
        allTweets.sort((a, b) -> b.time - a.time);

        List<Integer> result = new ArrayList<>();

        // Take at most 10
        for (int i = 0; i < Math.min(10, allTweets.size()); i++) {
            result.add(allTweets.get(i).tweetId);
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {

        following.putIfAbsent(followerId, new HashSet<>());

        following.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {

        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}
